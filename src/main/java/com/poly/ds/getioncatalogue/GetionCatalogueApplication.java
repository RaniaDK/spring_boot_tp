package com.poly.ds.getioncatalogue;

import com.poly.ds.getioncatalogue.entities.Categorie;
import com.poly.ds.getioncatalogue.entities.Produit;
import com.poly.ds.getioncatalogue.repository.CategorieRepository;
import com.poly.ds.getioncatalogue.repository.ProduitRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class GetionCatalogueApplication {


    CommandLineRunner commandLineRunner(ProduitRepository produitRepository, CategorieRepository categorieRepository) {
        return args -> {
            Categorie c1 = new Categorie(null,"informatique", null);
            Categorie c2 = Categorie.builder()
                    .nom("electronique")
                    .build();
            categorieRepository.save(c1);
            categorieRepository.save(c2);

            produitRepository.save(Produit.builder()
                    .name("PC")
                    .category(c1)
                    .price(5000)
                    .quantity(5)
                    .build());

            produitRepository.save(Produit.builder()
                    .name("clavier")
                    .category(c1)
                    .price(100)
                    .quantity(10)
                    .build());

            produitRepository.save(Produit.builder()
                    .name("souris")
                    .category(c2)
                    .price(50)
                    .quantity(5)
                    .build());

        };

    }
    public static void main(String[] args) {
        SpringApplication.run(GetionCatalogueApplication.class, args);
    }

}
