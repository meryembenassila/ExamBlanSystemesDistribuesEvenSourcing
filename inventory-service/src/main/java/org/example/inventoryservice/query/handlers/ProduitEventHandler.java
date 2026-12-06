package org.example.inventoryservice.query.handlers;



import org.axonframework.eventhandling.EventHandler;

import org.example.inventoryservice.events.ProductCreatedEvent;
import org.example.inventoryservice.events.ProductDeletedEvent;
import org.example.inventoryservice.events.ProductUpdatedEvent;

import org.example.inventoryservice.query.entities.Produit;
import org.example.inventoryservice.query.entities.Category;
import org.example.inventoryservice.query.repositories.CategoryRepository;

import org.example.inventoryservice.query.repositories.ProduitRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service

public class ProduitEventHandler {

    @Autowired
    ProduitRepository productRepository;
    @Autowired
    CategoryRepository categoryRepository;


    @EventHandler
    public void on(ProductCreatedEvent event){
        Produit product = new Produit();
        product.setId(event.getId());//!!!!!l'id de event , on le genere pas
        product.setName(event.getName());
        product.setPrice(event.getPrice());
        product.setQuantity(event.getQuantity());
        product.setStatus(event.getStatus());
        Category category = categoryRepository.findById(event.getCategoryId()).orElse(null);
        if (category ==null) throw new RuntimeException("category not found");
        product.setCategory(category);

        productRepository.save(product);

    }


    @EventHandler
    public void on(ProductUpdatedEvent event){
        Produit product = productRepository.findById(event.getId()).orElse(null);

        if(product == null) throw new RuntimeException("product not found ");

        product.setName(event.getName());
      product.setPrice(event.getPrice());
      product.setStatus(event.getStatus());
      product.setQuantity(event.getQuantity());
     Category category = categoryRepository.findById(event.getCategoryId()).orElse(null);
      if(category== null ) throw new RuntimeException("caterory not found ");

      product.setCategory(category);
        productRepository.save(product);

    }


    @EventHandler
    public void on(ProductDeletedEvent event){
        Produit product = productRepository.findById(event.getId()).orElse(null);

        if(product == null) throw new RuntimeException("product not found ");
        productRepository.deleteById(event.getId());

    }
}
