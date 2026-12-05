package org.example.orderservice.command.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;
import org.example.orderservice.query.entities.StatusComande;

import java.util.Date;
import java.util.List;
@AllArgsConstructor
@Getter

public class AddCommandeCommand {
@TargetAggregateIdentifier
    private String id ;

    private Date datecommande ;
    private Date datelivraison ;
    private String adresselivraison ;
    private StatusComande statusComande ;

    private String idclient;
    private List<LigneCommandeCommand> ligneCommandescommande;
}
