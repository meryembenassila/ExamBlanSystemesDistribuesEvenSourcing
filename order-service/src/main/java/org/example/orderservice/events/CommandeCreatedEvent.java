package org.example.orderservice.events;


import lombok.AllArgsConstructor;
import lombok.Getter;
import org.example.orderservice.query.entities.StatusComande;

import java.util.Date;
import java.util.List;

@AllArgsConstructor
@Getter
public class CommandeCreatedEvent {
    private String id ;

    private Date datecommande ;
    private Date datelivraison ;
    private String adresselivraison ;
    private StatusComande statusComande ;

    private String idclient;
    private List<LigneCommandeEvent> ligneCommandesEvent;
}
