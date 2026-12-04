package org.example.customerservice.command.commands;


import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Getter
@AllArgsConstructor
public class DeleteCustomerCommand {
    @TargetAggregateIdentifier
    private String id;
}