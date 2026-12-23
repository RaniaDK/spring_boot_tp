package com.poly.ds.getioncatalogue.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.poly.ds.getioncatalogue.entities.Categorie;


public interface CategorieRepository extends JpaRepository<Categorie, Long> {
    Categorie findByNom(String nom);
}
