package org.example.inventoryservice.dtos;

import org.example.inventoryservice.enums.ProductStatus;

public record AddNewProductRequestDTO(
        String name,
        double price,
        int quantity,
        ProductStatus status,
        String categoryId

) {

}
