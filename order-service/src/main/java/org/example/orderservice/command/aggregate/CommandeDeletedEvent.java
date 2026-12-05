package org.example.orderservice.command.aggregate;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class CommandeDeletedEvent {
 private String id;
}
