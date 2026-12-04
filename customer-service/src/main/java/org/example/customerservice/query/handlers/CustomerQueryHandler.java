package org.example.customerservice.query.handlers;

import org.axonframework.queryhandling.QueryHandler;
import org.example.customerservice.query.queries.GetAllCustomerQuery;
import org.example.customerservice.query.entities.Customer;
import org.example.customerservice.query.queries.GetCustomerQuery;
import org.example.customerservice.query.repositories.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;


@Component
public class CustomerQueryHandler {

    @Autowired
    CustomerRepository customerRepository;

    @QueryHandler
    public List<Customer> on(GetAllCustomerQuery getAllAccountsQuery){
        return customerRepository.findAll();
    }

    @QueryHandler
    public Customer on(GetCustomerQuery getCustomerQuery){
        Customer customer = customerRepository.findById(getCustomerQuery.getId()).orElse(null);
        if(customer == null ) throw new RuntimeException("customer not found");
        return customer;
    }
}
