package org.example.orderservice.command.commands;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@AllArgsConstructor
@Getter
public class LigneCommandeCommand {
    @TargetAggregateIdentifier

    private String id ;
    private int quantity;
    private double prixunitaire;
    private double remise;

    private String idProduit;
}
