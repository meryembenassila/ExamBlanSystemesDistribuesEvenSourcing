package org.example.inventoryservice.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor

public class UpdateCategoryDTO {
    private String name;
    private String desciption;
}
