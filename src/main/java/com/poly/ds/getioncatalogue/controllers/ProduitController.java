
package com.poly.ds.getioncatalogue.controllers;

import com.poly.ds.getioncatalogue.entities.Produit;
import com.poly.ds.getioncatalogue.service.IServiceProduit;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/produits")
public class ProduitController {

    private IServiceProduit serviceProduit;

    @GetMapping("/all")
    public List<Produit> getAll() {
        return serviceProduit.getAllProducts();
    }

    @GetMapping("/{id}")
    public Produit getProductById(@PathVariable Long id) {
        return serviceProduit.getProduct(id);
    }

    @GetMapping("/filter")
    public List<Produit> getProductsByMC(@RequestParam String mc) {
        return serviceProduit.getProductsByMC(mc);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteProduct(@PathVariable Long id) {
        serviceProduit.deleteProduct(id);
    }

    @PostMapping("/add")
    public void addProduct(@RequestBody Produit produit) {
        serviceProduit.addProduct(produit);
    }

    @PutMapping("/update/{id}")
    public void updateProduct(
            @PathVariable Long id,
            @RequestBody Produit produit) {
        serviceProduit.updateProduct(id, produit);
    }
}
