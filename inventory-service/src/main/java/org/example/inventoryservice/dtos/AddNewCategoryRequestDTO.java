package org.example.inventoryservice.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter

public class AddNewCategoryRequestDTO {
    private String name;
    private String desciption;
}
