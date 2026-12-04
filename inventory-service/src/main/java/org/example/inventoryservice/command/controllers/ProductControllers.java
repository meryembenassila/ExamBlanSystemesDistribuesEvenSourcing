package org.example.inventoryservice.command.controllers;



import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;

import org.example.inventoryservice.command.commands.AddProductCommand;
import org.example.inventoryservice.command.commands.DeleteProductCommand;
import org.example.inventoryservice.command.commands.UpdateProductCommand;
import org.example.inventoryservice.dtos.AddNewProductRequestDTO;
import org.example.inventoryservice.dtos.UpdateProductDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("products/commands")
@Slf4j



public class ProductControllers {


    @Autowired
    private CommandGateway commandGateway;


    @PostMapping("/add")
    public CompletableFuture<String> AddNewCustomer(
            @RequestBody AddNewProductRequestDTO request) {

        AddProductCommand command = new AddProductCommand(
                UUID.randomUUID().toString(),
                request.name(),
                request.price(),
                request.quantity(),
                request.status(),
                request.categoryId()
            
        );
        CompletableFuture<String> result = commandGateway.send(command);

        return result;
    }



    @PostMapping("/update/{id}")
    public CompletableFuture<String> CreditNewAccount(
            @RequestBody UpdateProductDTO request, @PathVariable String id) {

        UpdateProductCommand response = new UpdateProductCommand(
                id,
                request.name(),
                request.price(),
                request.quantity(),
                request.status(),
                request.categoryId()
        );
        CompletableFuture<String> result = commandGateway.send(response);

        return result;
    }



    @DeleteMapping("/delete/{id}")
    public void CreditNewAccount(@PathVariable String id) {

        DeleteProductCommand response = new DeleteProductCommand(id);

        commandGateway.send(response);
    }
}

