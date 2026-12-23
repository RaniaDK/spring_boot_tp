package com.poly.ds.getioncatalogue.service;

import com.poly.ds.getioncatalogue.entities.Produit;
import com.poly.ds.getioncatalogue.repository.ProduitRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@AllArgsConstructor
@Service
public class ServiceProduit implements IServiceProduit {


    private ProduitRepository produitRepository;
    @Override
    public void addProduct(Produit produit) {
        produitRepository.save(produit);

    }

    @Override
    public void updateProduct(Long id, Produit produit) {

        Produit p =getProduct(id);
        if(p != null){
            p.setName(produit.getName());
            p.setPrice(produit.getPrice());
            p.setQuantity(produit.getQuantity());
            p.setCategory(produit.getCategory());
            produitRepository.save(p);
        }

    }

    @Override
    public void deleteProduct(Long id) {
        produitRepository.deleteById(id);
    }

    @Override
    public Produit getProduct(Long id) {
        return produitRepository.findById(id).orElse(null);
    }

    @Override
    public List<Produit> getAllProducts() {
        return produitRepository.findAll();
    }

    @Override
    public List<Produit> getProductsByMC(String mc) {
        return produitRepository.findByNameContains(mc);
    }
}
