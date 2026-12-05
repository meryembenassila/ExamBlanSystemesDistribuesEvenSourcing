package org.example.orderservice.command.aggregate;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class LigneCommandeEvent {

    private String id;
    private int quantity;
    private double prixunitaire;
    private double remise;
    private String idProduit;
}
