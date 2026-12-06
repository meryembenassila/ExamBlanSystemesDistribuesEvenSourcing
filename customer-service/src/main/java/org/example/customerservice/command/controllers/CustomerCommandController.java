package org.example.customerservice.command.controllers;

import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.axonframework.eventsourcing.eventstore.EventStore;
import org.example.customerservice.command.commands.AddCustomerCommand;
import org.example.customerservice.command.commands.DeleteCustomerCommand;
import org.example.customerservice.command.commands.UpdateCustomerCommand;
import org.example.customerservice.dtos.AddNewCustomerRequestDTO;
import org.example.customerservice.dtos.UpdateCustomerDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("customers/commands")
@Slf4j



public class CustomerCommandController {


    @Autowired
    private CommandGateway commandGateway;
    @Autowired
    private EventStore eventStore;

    @PreAuthorize("hasAuthority('ADMIN')")
    @PostMapping("/add")
    public CompletableFuture<String> AddNewCustomer(
            @RequestBody AddNewCustomerRequestDTO request) {

        AddCustomerCommand command = new AddCustomerCommand(
                UUID.randomUUID().toString(),
                request.nom(),
                request.adresse(),
                request.email(),
                request.tel()
        );
        CompletableFuture<String> result = commandGateway.send(command);

        return result;
    }



    @PostMapping("/update/{id}")
    public CompletableFuture<String> CreditNewAccount(
            @RequestBody UpdateCustomerDTO request, @PathVariable String id) {

        UpdateCustomerCommand response = new UpdateCustomerCommand(
                 id,//!!!! id qui vient de l'url
                request.nom(),
                request.adresse(),
                request.email(),
                request.tel()
        );
        CompletableFuture<String> result = commandGateway.send(response);

        return result;
    }



    @DeleteMapping("/delete/{id}")
    public void CreditNewAccount(@PathVariable String id) {

        DeleteCustomerCommand response = new DeleteCustomerCommand(id);

        commandGateway.send(response);
    }
}
