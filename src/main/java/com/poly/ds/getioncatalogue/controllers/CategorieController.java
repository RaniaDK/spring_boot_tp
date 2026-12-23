package com.poly.ds.getioncatalogue.controllers;

import com.poly.ds.getioncatalogue.entities.Categorie;
import com.poly.ds.getioncatalogue.service.IServiceCategorie;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/categories")

public class CategorieController {

    private IServiceCategorie serviceCategorie;

    @GetMapping("/all")
    public List<Categorie> getAllCategories() {
        return serviceCategorie.getAllCategories();
    }
    @GetMapping("/{id}")
    public Categorie getCategorie(@PathVariable Long id) {
        return serviceCategorie.getCategories(id);
    }
    @PostMapping("/add")
    public void addCategorie(@RequestBody Categorie categorie) {
        serviceCategorie.addCategorie(categorie);
    }
    @DeleteMapping("/delete/{id}")
    public void deleteCategorie(@PathVariable Long id) {
         serviceCategorie.deleteCategorie(id);
    }

}
