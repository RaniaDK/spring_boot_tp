package com.poly.ds.mcp_knowleg_server.Rag;

import lombok.AllArgsConstructor;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.TextReader;
import org.springframework.ai.reader.pdf.PagePdfDocumentReader;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;
//badelna hedhi
import jakarta.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class IngestionService {
    private VectorStore vectorStore;

    @PostConstruct
    public void IngestionDocuments() {

        System.out.println("-----debut d'ingestion-----");
        List<Document> list = new ArrayList<>();
        list.addAll( new TextReader("classpath:docs/garantie.txt").read());
        list.addAll( new PagePdfDocumentReader("classpath:docs/cgv.pdf").read());
        list.addAll( new TextReader("classpath:docs/livraison.txt").read());
        list.addAll( new TextReader("classpath:docs/retour.txt").read());
//zedna hedhi
        TokenTextSplitter splitter = TokenTextSplitter.builder()
                        .withChunkSize(100)
                                .build();

        List<Document> chunks = splitter.apply(list);
        System.out.println("nombre de chunks"+chunks.size());

        vectorStore.add(chunks);


        System.out.println("-----fin d'ingestion-----");

    }
}
