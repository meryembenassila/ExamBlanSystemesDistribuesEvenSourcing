package org.example.orderservice.query.handlers;


import org.axonframework.queryhandling.QueryHandler;

import org.example.orderservice.query.controllers.GetAllCommandeQuery;
import org.example.orderservice.query.entities.Commande;
import org.example.orderservice.query.entities.LigneCommande;
import org.example.orderservice.query.model.Client;
import org.example.orderservice.query.model.Produit;
import org.example.orderservice.query.openfeign.CustomerRestClient;
import org.example.orderservice.query.openfeign.ProduitRestClient;
import org.example.orderservice.query.repositories.CommandeRepository;
import org.example.orderservice.query.repositories.LigneCommandeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;


@Component
public class OrderQueryhandler {

    @Autowired
    CommandeRepository commandeRepository;
    @Autowired
    LigneCommandeRepository ligneCommandeRepository;
    @Autowired
    CustomerRestClient customerRestClient;
    @Autowired
    ProduitRestClient produitRestClient;


    @QueryHandler
    public List<Commande> on(GetAllCommandeQuery getAllAccountsQuery) {

        List<Commande> commandes = commandeRepository.findAll();

        commandes.forEach(commande -> {

            // Récupérer le client avec OpenFeign
            Client client = customerRestClient.getClientById(
                    commande.getIdclient()
            );
            commande.setClient(client);

            // !!!!!!!Récupérer les lignes de commande
            //List<LigneCommande> ligneCommandes =ligneCommandeRepository.findByCommandeId(commande.getId());

            List<LigneCommande> ligneCommandes = commande.getLigneCommandes();


            // Récupérer les produits avec OpenFeign
            ligneCommandes.forEach(ligneCommande -> {

                Produit produit = produitRestClient.getProduitById(
                        ligneCommande.getIdProduit()
                );
                System.out.println(produit);



                ligneCommande.setProduit(produit);


            });


            commande.setLigneCommandes(ligneCommandes);
        });

        return commandes;
    }

}
