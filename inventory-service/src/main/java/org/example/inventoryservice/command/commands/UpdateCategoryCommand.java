package org.example.inventoryservice.command.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@AllArgsConstructor
@Getter
public class UpdateCategoryCommand {
    @TargetAggregateIdentifier
    private String id;
    private String name;
    private String desciption;
}
