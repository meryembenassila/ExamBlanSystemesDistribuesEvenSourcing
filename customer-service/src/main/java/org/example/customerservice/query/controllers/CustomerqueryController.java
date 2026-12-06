package org.example.customerservice.query.controllers;


import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.example.customerservice.query.entities.Customer;
import org.example.customerservice.query.queries.GetAllCustomerQuery;
import org.example.customerservice.query.queries.GetCustomerQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("customers/query")
public class CustomerqueryController {

    @Autowired
    private QueryGateway queryGateway;

    @PreAuthorize("hasAuthority('USER')")
    @GetMapping("/customers")
    public CompletableFuture<List<Customer>> getAllCustomers(){
        CompletableFuture<List<Customer>> response = queryGateway.query(new GetAllCustomerQuery(), ResponseTypes.multipleInstancesOf(Customer.class));
        //ResponseTypes.multipleInstancesOf(Customer.class) : indique à Axon que le résultat attendu est une collection d'objets Customer.
        return response;
    }


    @GetMapping("/customers/{id}")
    public CompletableFuture<Customer> getCustomer(@PathVariable String id){
        CompletableFuture<Customer> response = queryGateway.query(new GetCustomerQuery(id), ResponseTypes.instanceOf(Customer.class));
        return response;
    }



}
