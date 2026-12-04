package org.example.customerservice.command.commands;


import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

@Getter
@AllArgsConstructor
public class UpdateCustomerCommand {
    @TargetAggregateIdentifier
    private String id;

    private String name;
    private String email;
    private String address;
    private String phone;
}