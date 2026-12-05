package org.example.orderservice.query.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data

public class Client {

    private String id;
    private String name;
    private String address;
    private String email;
    private String phone;

}
