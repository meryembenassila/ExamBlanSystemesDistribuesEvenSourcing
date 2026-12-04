package org.example.inventoryservice.query.controllers;


import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;

import org.example.inventoryservice.query.entities.Category;
import org.example.inventoryservice.query.queries.GetAllCategoryQuery;
import org.example.inventoryservice.query.queries.GetCategoryQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("Categorys/query")
public class CategoryQueryController {

    @Autowired
    private QueryGateway queryGateway;

    @GetMapping("/Categorys")
    public CompletableFuture<List<Category>> getAllCategorys(){
        CompletableFuture<List<Category>> response = queryGateway.query(new GetAllCategoryQuery(), ResponseTypes.multipleInstancesOf(Category.class));
        //ResponseTypes.multipleInstancesOf(Category.class) : indique à Axon que le résultat attendu est une collection d'objets Category.
        return response;
    }


    @GetMapping("/Categorys/{id}")
    public CompletableFuture<Category> getCategory(@PathVariable String id){
        CompletableFuture<Category> response = queryGateway.query(new GetCategoryQuery(id), ResponseTypes.instanceOf(Category.class));
        return response;
    }



}


