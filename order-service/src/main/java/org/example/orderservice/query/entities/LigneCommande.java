package org.example.orderservice.query.entities;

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
    private String quantity;
    private double prixunitaire;
    private String remise;

    @ManyToOne
    private Commande commande;

    private String idProduit;
    @Transient
    private Produit produit;
}
