package org.example.inventoryservice.command.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;
import org.example.inventoryservice.enums.ProductStatus;

@AllArgsConstructor
@Getter
public class AddProductCommand
 {
     @TargetAggregateIdentifier
     private String id;
     private String name;
     private double price;
     private  int quantity;
     private ProductStatus status;
     private String categoryId;
}