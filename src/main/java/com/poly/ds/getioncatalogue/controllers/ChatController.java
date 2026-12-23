package com.poly.ds.getioncatalogue.controllers;

import com.poly.ds.getioncatalogue.tools.ProductTools;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.mcp.SyncMcpToolCallbackProvider;
import org.springframework.ai.retry.NonTransientAiException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatController {
    private ChatClient chatClient;

    public ChatController(ChatClient.Builder chatClient, ChatMemory chatMemory, SyncMcpToolCallbackProvider productTools) {
       this.chatClient = chatClient
               .defaultAdvisors(
                       a->a.advisors(MessageChatMemoryAdvisor.builder(chatMemory).build())
                               .param(ChatMemory.CONVERSATION_ID,"default")
               )
               .defaultTools(productTools)
               .defaultSystem("""
                       Tu es l’ assistant du service client de la boutique Polytechnique Sousse .
                                                                               Tu disposes de deux familles d’outils distants :
                                                                               1. Les outils PRODUITS ( searchProducts ,getProductsByCategory ...) : prix , stock et categorie des produits du catalogue .
                                                                               2. L’outil DOCUMENTS ( searchKnowledgeBase ) : regles de la boutique ( retours , remboursements , livraison , garantie , moyens de
                                                                               paiement ).
                                                                               Regles :
                                                                               - Si la question necessite plusieurs informations , appelle plusieurs outils avant de repondre .
                                                                               - Pour une salutation ou une question de politesse , reponds directement sans outil .
                                                                               - Si aucun outil ne fournit l’information , reponds : "Je ne sais pas "
                                                                               .- Ne donne jamais d’ informations inventees .
                    """)
               .build();
    }

    @GetMapping("/agent")
    public String chat(@RequestParam("message") String message) {

        return chatClient.prompt()
                .user(message)
                .call()
                .content();
    }

    @ExceptionHandler(NonTransientAiException.class)
    public ResponseEntity<String> handleAiError(NonTransientAiException e) {
        if (e.getMessage() != null && e.getMessage().contains("429")) {
            return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS)
                    .body("L'assistant est très sollicité. Réessayez dans quelques secondes.");
        }
        return ResponseEntity.status(HttpStatus.BAD_GATEWAY)
                .body("Le service d'IA est momentanément indisponible.");
    }
}
