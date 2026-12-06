package org.example.orderservice.command.aggregate;


import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;
import org.example.orderservice.command.commands.AddCommandeCommand;
import org.example.orderservice.command.commands.DeleteCommandeCommand;
import org.example.orderservice.events.CommandeCreatedEvent;
import org.example.orderservice.events.CommandeDeletedEvent;
import org.example.orderservice.events.LigneCommandeEvent;
import org.example.orderservice.query.entities.StatusComande;

import java.util.Date;
import java.util.List;


@Aggregate
@Slf4j
public class OrderAggregate {
    @AggregateIdentifier

    private String id ;

    private Date datecommande ;
    private Date datelivraison ;
    private String adresselivraison ;
    private StatusComande statusComande ;

    private String idclient;
    private List<LigneCommandeEvent> ligneCommandes;




    //pour Axon
    public OrderAggregate(){};


    @CommandHandler
    public OrderAggregate(AddCommandeCommand command) {

        System.out.println("COMMANDE HANDLER EXECUTED");
        log.info("############# CommandHandler : AddCommandeCommand created ##########################");

        List<LigneCommandeEvent> lignes = command.getLigneCommandescommande()
                .stream()
                .map(dto -> new LigneCommandeEvent(
                        dto.getId(),
                        dto.getQuantity(),
                        dto.getPrixunitaire(),

                        dto.getRemise(),
                        dto.getIdProduit()
                ))
                .toList();

        AggregateLifecycle.apply(new CommandeCreatedEvent(
                command.getId(),
                command.getDatecommande(),
                command.getDatelivraison(),
                command.getAdresselivraison(),
                command.getStatusComande(),
                command.getIdclient(),
                lignes
        ));
    }


    @EventSourcingHandler
    public void on(CommandeCreatedEvent event) {

        this.id = event.getId();
        this.datecommande = event.getDatecommande();
        this.datelivraison = event.getDatelivraison();
        this.adresselivraison = event.getAdresselivraison();
        this.statusComande = event.getStatusComande();
        this.idclient = event.getIdclient();
        this.ligneCommandes = event.getLigneCommandesEvent();
    }










    @CommandHandler
    public void handle(DeleteCommandeCommand command){ //!!!! initialise l'etat de l'agregat
        System.out.println("COMMANDE HANDLER EXECUTED");
        log.info("############# CommandHandler : DeleteCommandeCommand created ########################## ");
        AggregateLifecycle.apply(new CommandeDeletedEvent(
                command.getId()
        ));
    }



    @EventSourcingHandler
    public void on(CommandeDeletedEvent event){
        System.out.println("EVENT SOURCING HANDLER EXECUTED");
        log.info("############# EventSourcingHandler : CommandeDeletedEvent occured ########################## ");
        AggregateLifecycle.markDeleted();

    }
}
