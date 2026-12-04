package org.example.inventoryservice.query.entities;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.inventoryservice.enums.ProductStatus;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data

public class Produit {
    @Id
    private String id;
    private String name;
    private double price;
    private int quantity;
    private ProductStatus status;

    @ManyToOne
    private Category category;

}
