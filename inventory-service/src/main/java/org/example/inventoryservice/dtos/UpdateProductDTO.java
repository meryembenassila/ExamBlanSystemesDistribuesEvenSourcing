package org.example.inventoryservice.dtos;

import org.example.inventoryservice.enums.ProductStatus;

public record UpdateProductDTO(
        String name,
        double price,
        int quantity,
        ProductStatus status,
        String categoryId
) {

}
