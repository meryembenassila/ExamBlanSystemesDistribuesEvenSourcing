package org.example.customerservice.query.handlers;


import org.axonframework.eventhandling.EventHandler;
import org.example.customerservice.events.CustomerCreatedEvent;
import org.example.customerservice.events.CustomerDeletedEvent;
import org.example.customerservice.events.CustomerUpdatedEvent;
import org.example.customerservice.query.entities.Customer;
import org.example.customerservice.query.repositories.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service

public class CustomerEventHandler {

    @Autowired
    CustomerRepository customerRepository;


    @EventHandler
    public void on(CustomerCreatedEvent event){
        Customer customer = new Customer();
       customer.setId(event.getId());//!!!!!l'id de event , on le genere pas
        customer.setName(event.getName());
        customer.setEmail(event.getEmail());
        customer.setPhone(event.getPhone());
        customer.setAddress(event.getAddress());
        customerRepository.save(customer);

    }


    @EventHandler
    public void on(CustomerUpdatedEvent event){
       Customer customer = customerRepository.findById(event.getId()).orElse(null);

       if(customer == null) throw new RuntimeException("customer not found ");

        customer.setName(event.getName());
        customer.setEmail(event.getEmail());
        customer.setPhone(event.getPhone());
        customer.setAddress(event.getAddress());
        customerRepository.save(customer);

    }


    @EventHandler
    public void on(CustomerDeletedEvent event){
        Customer customer = customerRepository.findById(event.getId()).orElse(null);

        if(customer == null) throw new RuntimeException("customer not found ");
        customerRepository.deleteById(event.getId());

    }
}
