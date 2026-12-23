package com.poly.ds.getioncatalogue.service;

import com.poly.ds.getioncatalogue.entities.Categorie;
import com.poly.ds.getioncatalogue.entities.Produit;
import com.poly.ds.getioncatalogue.repository.CategorieRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service

public class ServiceCategorie implements IServiceCategorie {
    private CategorieRepository categorieRepository;
    @Override
    public void addCategorie(Categorie categorie) {
         categorieRepository.save(categorie);

    }

    @Override
    public List<Categorie> getAllCategories() {
        return categorieRepository.findAll();
    }
    @Override
    public Categorie getCategories(Long id) {
        return categorieRepository.findById(id).orElse(null);
    }
    @Override
    public void deleteCategorie(Long id) {
        Categorie c = categorieRepository.findById(id).orElse(null);
        if (c != null) {
            for (Produit p: c.getProduits()) {
                p.setCategory(null);
            }
        }
         categorieRepository.deleteById(id);

    }




}
