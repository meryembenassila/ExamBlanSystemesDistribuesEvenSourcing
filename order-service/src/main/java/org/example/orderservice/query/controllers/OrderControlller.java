package org.example.orderservice.query.controllers;



import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;

import org.example.orderservice.query.entities.Commande;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("commandes/query")
public class OrderControlller {

    @Autowired
    private QueryGateway queryGateway;

    @GetMapping("/commandes")
    public CompletableFuture<List<Commande>> getAllCommandes(){
        CompletableFuture<List<Commande>> response = queryGateway.query(new GetAllCommandeQuery(), ResponseTypes.multipleInstancesOf(Commande.class));
        //ResponseTypes.multipleInstancesOf(Commande.class) : indique à Axon que le résultat attendu est une collection d'objets Commande.
        return response;
    }


  



}
