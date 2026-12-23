package com.poly.ds.mcpserver.repository;


import com.poly.ds.mcpserver.entities.Categorie;
import org.springframework.data.jpa.repository.JpaRepository;


public interface CategorieRepository extends JpaRepository<Categorie, Long> {
    Categorie findByNom(String nom);
}
