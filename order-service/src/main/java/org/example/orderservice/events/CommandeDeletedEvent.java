package org.example.orderservice.events;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class CommandeDeletedEvent {
 private String id;
}
