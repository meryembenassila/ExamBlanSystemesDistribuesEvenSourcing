package org.example.inventoryservice.query.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.inventoryservice.enums.ProductStatus;

import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data

public class Category {

    @Id
    private String id;
    private String name;
    private String description;
    @OneToMany(mappedBy = "category")
    @JsonIgnore
    private List<Produit> produits;
}
