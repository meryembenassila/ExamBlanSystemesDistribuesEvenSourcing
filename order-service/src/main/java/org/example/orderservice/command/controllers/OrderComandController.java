package org.example.orderservice.command.controllers;






import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.gateway.CommandGateway;

import org.example.orderservice.command.commands.AddCommandeCommand;
import org.example.orderservice.command.commands.DeleteCommandeCommand;
import org.example.orderservice.command.commands.LigneCommandeCommand;
import org.example.orderservice.command.dtos.AddNewCommandeRequestDTO;

import org.example.orderservice.query.entities.StatusComande;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("order/commands")
@Slf4j



public class OrderComandController {


    @Autowired
    private CommandGateway commandGateway;


    @PostMapping("/add")
    public CompletableFuture<String> AddNewCustomer(
            @RequestBody AddNewCommandeRequestDTO request) {

        List<LigneCommandeCommand> lignes = request.getLigneCommandesdto()
                .stream()
                .map(dto -> new LigneCommandeCommand(
                        UUID.randomUUID().toString(),
                        dto.getQuantity(),
                        dto.getPrixunitaire(),
                        dto.getRemise(),
                        dto.getIdProduit()

                ))
                .toList();

        AddCommandeCommand command = new AddCommandeCommand(
                UUID.randomUUID().toString(),
                new Date(),
                request.getDatelivraison(),
                request.getAdresselivraison(),
                StatusComande.CREE,
                request.getIdclient(),
                lignes


        );
        CompletableFuture<String> result = commandGateway.send(command);

        return result;
    }





    @DeleteMapping("/delete/{id}")
    public void CreditNewAccount(@PathVariable String id) {

        DeleteCommandeCommand response = new DeleteCommandeCommand(id);

        commandGateway.send(response);
    }
}

