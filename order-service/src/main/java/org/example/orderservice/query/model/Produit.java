package org.example.orderservice.query.model;

import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.example.orderservice.query.model.Category;

@AllArgsConstructor
@Data
public class Produit {

    private String id;
    private String name;
    private double price;
    private int quantity;

    private ProductStatus status;

    private Category category;
}
