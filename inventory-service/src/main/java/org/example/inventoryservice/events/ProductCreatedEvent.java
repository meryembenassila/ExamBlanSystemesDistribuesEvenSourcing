package org.example.inventoryservice.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.example.inventoryservice.enums.ProductStatus;

@AllArgsConstructor
@Getter
public class ProductCreatedEvent {
    private String id;
    private String name;
    private double price;
    private  int quantity;
    private ProductStatus status;
    private String categoryId;
}
