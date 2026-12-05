package org.example.inventoryservice.query.controllers;


import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;

import org.example.inventoryservice.query.entities.Produit;
import org.example.inventoryservice.query.queries.GetAllProduitQuery;
import org.example.inventoryservice.query.queries.GetProduitQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("inventory/query")
public class ProduitQueryController {

    @Autowired
    private QueryGateway queryGateway;

    @GetMapping("/produits")
    public CompletableFuture<List<Produit>> getAllProduits(){
        CompletableFuture<List<Produit>> response = queryGateway.query(new GetAllProduitQuery(), ResponseTypes.multipleInstancesOf(Produit.class));
        //ResponseTypes.multipleInstancesOf(Produit.class) : indique à Axon que le résultat attendu est une collection d'objets Produit.
        return response;
    }


    @GetMapping("/produits/{id}")
    public CompletableFuture<Produit> getProduit(@PathVariable String id){
        CompletableFuture<Produit> response = queryGateway.query(new GetProduitQuery(id), ResponseTypes.instanceOf(Produit.class));
        return response;
    }



}

