package org.example.inventoryservice.command.controllers;




import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.gateway.CommandGateway;

import org.example.inventoryservice.command.commands.AddCategoryCommand;
import org.example.inventoryservice.command.commands.DeleteCategoryCommand;
import org.example.inventoryservice.command.commands.UpdateCategoryCommand;

import org.example.inventoryservice.dtos.AddNewCategoryRequestDTO;
import org.example.inventoryservice.dtos.UpdateCategoryDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("categorys/commands")
@Slf4j



public class CategoryController {


    @Autowired
    private CommandGateway commandGateway;


    @PostMapping("/add")
    public CompletableFuture<String> AddNewCustomer(
            @RequestBody AddNewCategoryRequestDTO request) {

        AddCategoryCommand command = new AddCategoryCommand(
                UUID.randomUUID().toString(),
                request.getName(),
                request.getDesciption()

        );
        CompletableFuture<String> result = commandGateway.send(command);

        return result;
    }



    @PostMapping("/update/{id}")
    public CompletableFuture<String> CreditNewAccount(
            @RequestBody UpdateCategoryDTO request, @PathVariable String id) {

        UpdateCategoryCommand response = new UpdateCategoryCommand(
                id,
                request.getName(),
                request.getDesciption()
        );
        CompletableFuture<String> result = commandGateway.send(response);

        return result;
    }



    @DeleteMapping("/delete/{id}")
    public void CreditNewAccount(@PathVariable String id) {

        DeleteCategoryCommand response = new DeleteCategoryCommand(id);

        commandGateway.send(response);
    }
}

