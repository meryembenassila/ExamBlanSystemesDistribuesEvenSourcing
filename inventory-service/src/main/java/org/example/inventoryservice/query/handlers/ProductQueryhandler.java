package org.example.inventoryservice.query.handlers;


import org.axonframework.queryhandling.QueryHandler;

import org.example.inventoryservice.query.queries.GetAllProduitQuery;
import org.example.inventoryservice.query.queries.GetProduitQuery;
import org.example.inventoryservice.query.entities.Produit;
import org.example.inventoryservice.query.repositories.ProduitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;


@Component
public class ProductQueryhandler {

    @Autowired
    ProduitRepository produitRepository;

    @QueryHandler
    public List<Produit> on(GetAllProduitQuery getAllAccountsQuery){
        return produitRepository.findAll();
    }

    @QueryHandler
    public Produit on(GetProduitQuery getProduitQuery){
        Produit produit = produitRepository.findById(getProduitQuery.getId()).orElse(null);
        if(produit == null ) throw new RuntimeException("produit not found");
        return produit;
    }
}
