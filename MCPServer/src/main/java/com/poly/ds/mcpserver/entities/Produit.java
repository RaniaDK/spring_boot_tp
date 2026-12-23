package com.poly.ds.mcpserver.entities;

import com.poly.ds.mcpserver.entities.Categorie;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
public class Produit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private double price;

    private int quantity;

    @ManyToOne
    private Categorie category;
}