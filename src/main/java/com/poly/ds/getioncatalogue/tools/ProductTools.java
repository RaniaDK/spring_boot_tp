
package com.poly.ds.getioncatalogue.tools;

import com.poly.ds.getioncatalogue.entities.Categorie;
import com.poly.ds.getioncatalogue.entities.Produit;
import com.poly.ds.getioncatalogue.repository.CategorieRepository;
import com.poly.ds.getioncatalogue.repository.ProduitRepository;
import lombok.AllArgsConstructor;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.*;
import java.util.stream.Collectors;

@Component
@AllArgsConstructor

public class ProductTools {

    private ProduitRepository produitRepository;
    private CategorieRepository categorieRepository;

    @Tool(
            name = "getProduct",
            description = "Retourne un produit à partir de son identifiant unique"
    )
    public Produit getProduct(
            @ToolParam(description = "L'identifiant du produit") Long id
    ) {
        return produitRepository.findById(id).orElse(null);
    }

    @Tool(
            name = "getProducts",
            description = "Retourne la liste des produits existant dans la base de données"
    )
    public List<Produit> getAllProducts() {
        return produitRepository.findAll();
    }



    @Tool(
            name = "getStatistique",
            description = "Retourne les statistiques du catalogue : nombre total de produits, prix moyen, produit le moins cher et produit le plus cher."
    )
    public Map<String, Object> getStatistique() {

        List<Produit> produits = produitRepository.findAll();

        Map<String, Object> map = new HashMap<>();

        // Nombre total de produits
        map.put("nombre de produits", produits.size());

        // Vérifier si la liste est vide
        if (produits.isEmpty()) {
            map.put("prix moyen", 0.0);
            map.put("produit plus cher", null);
            map.put("produit moins cher", null);

            return map;
        }

        // Prix moyen
        double prixMoyen = produits.stream()
                .mapToDouble(p -> p.getPrice())
                .average()
                .orElse(0.0);

        map.put("prix moyen", prixMoyen);

        // Produit le plus cher
        Produit produitPlusCher = produits.stream()
                .max(Comparator.comparingDouble(Produit::getPrice))
                .orElse(null);

        map.put("produit plus cher", produitPlusCher);

        // Produit le moins cher
        Produit produitMoinsCher = produits.stream()
                .min(Comparator.comparingDouble(Produit::getPrice))
                .orElse(null);

        map.put("produit moins cher", produitMoinsCher);

        return map;
    }
    @Tool(
            name = "addProduct",
            description = "ajouter un nouveau produit dans la base de données MySQL"
    )
    public String addProduct(

            @ToolParam(description = "nom de produit")String nom,
            @ToolParam(description = "le prix de produit")double prix,
            @ToolParam(description = "la quantite du produit")int quantite,
            @ToolParam(description = "le nom de categorie")String nomCategorie
    )
    {
        if(prix == 0)return "prix invalide";
        if(quantite == 0)return "quantite invalide";

        Categorie c = categorieRepository.findByNom(nomCategorie);
        if(c == null)
            return "categorie invalide";

        Produit p = new Produit();
        p.setPrice(prix);
        p.setName(nom);
        p.setCategory(c);
        p.setQuantity(quantite);
        produitRepository.save(p);
        return "produit ajouter";
    }

}