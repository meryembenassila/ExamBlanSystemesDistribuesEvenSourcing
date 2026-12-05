package org.example.orderservice.query.model;

import jakarta.persistence.ManyToOne;
import org.example.orderservice.query.model.Caterory;

public class Produit {

    private String id;
    private String name;
    private double price;
    private int quantity;
    private ProductStatus status;

    @ManyToOne
    private Caterory category;
}
