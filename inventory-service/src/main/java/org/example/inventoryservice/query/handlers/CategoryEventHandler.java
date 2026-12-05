package org.example.inventoryservice.query.handlers;



import org.axonframework.eventhandling.EventHandler;

import org.example.inventoryservice.events.CategoryCreatedEvent;
import org.example.inventoryservice.events.CategoryDeletedEvent;
import org.example.inventoryservice.events.CategoryUpdatedEvent;

import org.example.inventoryservice.query.entities.Category;
import org.example.inventoryservice.query.entities.Category;
import org.example.inventoryservice.query.repositories.CategoryRepository;

import org.example.inventoryservice.query.repositories.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service

public class CategoryEventHandler {

    @Autowired
    CategoryRepository categoryRepository;




    @EventHandler
    public void on(CategoryCreatedEvent event){
        Category category = new Category();
        category.setId(event.getId());//!!!!!l'id de event , on le genere pas
        category.setName(event.getName());
        category.setDescription(event.getDesciption());

        categoryRepository.save(category);

    }


    @EventHandler
    public void on(CategoryUpdatedEvent event){
        Category category = categoryRepository.findById(event.getId()).orElse(null);

        if(category == null) throw new RuntimeException("category not found ");

        category.setName(event.getName());
        category.setDescription(event.getDesciption());
        categoryRepository.save(category);

    }


    @EventHandler
    public void on(CategoryDeletedEvent event){
        Category category = categoryRepository.findById(event.getId()).orElse(null);

        if(category == null) throw new RuntimeException("category not found ");
        categoryRepository.deleteById(event.getId());

    }
}
