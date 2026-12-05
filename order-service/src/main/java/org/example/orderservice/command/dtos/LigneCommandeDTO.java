package org.example.orderservice.command.dtos;

import jakarta.persistence.ManyToOne;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.example.orderservice.query.entities.Commande;
import org.example.orderservice.query.model.Produit;
@AllArgsConstructor
@Getter

public class LigneCommandeDTO {

    private int quantity;
    private double prixunitaire;
    private double remise;

    private String idProduit;

}
