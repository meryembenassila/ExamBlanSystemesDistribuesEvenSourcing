package org.example.inventoryservice.command.commands;


import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@AllArgsConstructor
@Getter

public class DeleteCategoryCommand {
    @TargetAggregateIdentifier
    private String id ;
}
