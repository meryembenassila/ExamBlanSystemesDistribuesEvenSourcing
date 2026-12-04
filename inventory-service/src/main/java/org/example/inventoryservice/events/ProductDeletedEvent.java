package org.example.inventoryservice.events;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor

public class ProductDeletedEvent {
  private String id ;
}
