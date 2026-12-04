package org.example.inventoryservice.events;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter

public class CategoryUpdatedEvent {
    private String id;
    private String name;
    private String desciption;
}
