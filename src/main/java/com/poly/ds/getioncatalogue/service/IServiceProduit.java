package com.poly.ds.getioncatalogue.service;

import com.poly.ds.getioncatalogue.entities.Produit;

import java.util.List;

public interface IServiceProduit {
    void addProduct(Produit produit);
    void updateProduct(Long id,Produit produit);
    void deleteProduct(Long id );
    Produit getProduct(Long id);
    List<Produit> getAllProducts();
    List<Produit> getProductsByMC(String mc);

}
