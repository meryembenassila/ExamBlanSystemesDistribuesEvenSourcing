package org.example.orderservice.query.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.orderservice.query.model.Produit;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity

public class LigneCommande {
@Id
    private String id;
    private int quantity;
    private double prixunitaire;
    private double remise;

    @ManyToOne
    @JsonIgnore
    private Commande commande;

    private String idProduit;
    @Transient
    private Produit produit;
}
