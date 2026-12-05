package org.example.orderservice.query.handlers;



import org.axonframework.eventhandling.EventHandler;

import org.example.orderservice.command.aggregate.CommandeCreatedEvent;
import org.example.orderservice.command.aggregate.CommandeDeletedEvent;
import org.example.orderservice.query.entities.Commande;
import org.example.orderservice.query.entities.LigneCommande;
import org.example.orderservice.query.model.Client;
import org.example.orderservice.query.model.Produit;
import org.example.orderservice.query.openfeign.CustomerRestClient;
import org.example.orderservice.query.openfeign.ProduitRestClient;
import org.example.orderservice.query.repositories.CommandeRepository;
import org.example.orderservice.query.repositories.LigneCommandeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service

public class OrderEventhandler {

    @Autowired
    CommandeRepository commandeRepository;
    @Autowired
    LigneCommandeRepository ligneCommandeRepository;





    @EventHandler
    public void on(CommandeCreatedEvent event){

        Commande commande = new Commande();
        commande.setId(event.getId());//!!!!!l'id de event , on le genere pas
       commande.setDatecommande(event.getDatecommande());
       commande.setAdresselivraison(event.getAdresselivraison());
      commande.setDatelivraison(event.getDatelivraison());
      commande.setStatusComande(event.getStatusComande());
      commande.setIdclient(event.getIdclient());


      List<LigneCommande> ligneCommandes = new ArrayList<>();
        event.getLigneCommandesEvent().forEach(ligneCommandeEvent -> {
            LigneCommande ligneCommande1 = new LigneCommande();
            ligneCommande1.setId(ligneCommandeEvent.getId());
            ligneCommande1.setQuantity(ligneCommandeEvent.getQuantity());
            ligneCommande1.setRemise(ligneCommandeEvent.getRemise());
            ligneCommande1.setPrixunitaire(ligneCommandeEvent.getPrixunitaire());
            ligneCommande1.setIdProduit(ligneCommandeEvent.getIdProduit());
            ligneCommande1.setCommande(commande);

            ligneCommandes.add(ligneCommande1);


            ligneCommandeRepository.save(ligneCommande1);


        });

        commande.setLigneCommandes(ligneCommandes);
        commandeRepository.save(commande);




    }





    @EventHandler
    public void on(CommandeDeletedEvent event){
        Commande commande = commandeRepository.findById(event.getId()).orElse(null);

        if(commande == null) throw new RuntimeException("commande not found ");
        commandeRepository.deleteById(event.getId());

    }
}
