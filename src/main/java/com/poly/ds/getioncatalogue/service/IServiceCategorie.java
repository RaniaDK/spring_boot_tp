package com.poly.ds.getioncatalogue.service;

import com.poly.ds.getioncatalogue.entities.Categorie;

import java.util.List;

public interface IServiceCategorie  {

    List<Categorie>getAllCategories();
   void deleteCategorie(Long id);
    void addCategorie(Categorie categorie);
    Categorie getCategories(Long id);

    //ajout,get all,get by id , delete
}
