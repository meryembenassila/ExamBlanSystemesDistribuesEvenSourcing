package org.example.orderservice.command.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@AllArgsConstructor
@Getter

public class DeleteCommandeCommand {
    @TargetAggregateIdentifier

    private String id;
}
