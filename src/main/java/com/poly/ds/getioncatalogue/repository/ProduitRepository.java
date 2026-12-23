package com.poly.ds.getioncatalogue.repository;

import com.poly.ds.getioncatalogue.entities.Produit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface ProduitRepository extends JpaRepository<Produit, Long> {

    List<Produit> findByNameContains(String name);

    // JPQL
    @Query("SELECT p FROM Produit p WHERE p.name LIKE %:x%")
    List<Produit> rechercheParMotCle(@Param("x") String mc);
}