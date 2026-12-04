package org.example.customerservice.aggregate;

import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;
import org.example.customerservice.command.commands.AddCustomerCommand;
import org.example.customerservice.command.commands.DeleteCustomerCommand;
import org.example.customerservice.command.commands.UpdateCustomerCommand;
import org.example.customerservice.events.CustomerCreatedEvent;
import org.example.customerservice.events.CustomerDeletedEvent;
import org.example.customerservice.events.CustomerUpdatedEvent;

@Aggregate
@Slf4j
public class CustomerAggregate {
    @AggregateIdentifier
    private String id;
    private String name;
    private String email;
    private String address;
    private String tel;


    //pour Axon
    public CustomerAggregate(){};


    @CommandHandler 
    public CustomerAggregate(AddCustomerCommand command){ //!!!! initialise l'etat de l'agregat
        System.out.println("CUSTOMER HANDLER EXECUTED");
        log.info("############# CommandHandler : AddCustomerCommand created ########################## ");
        AggregateLifecycle.apply(new CustomerCreatedEvent(
                            command.getId(),
                            command.getName(),
                            command.getAddress(),
                            command.getEmail(),
                            command.getPhone()
        ));
    }



    @EventSourcingHandler
    public void on(CustomerCreatedEvent event){
        System.out.println("EVENT SOURCING HANDLER EXECUTED");
        log.info("############# EventSourcingHandler : CustomerCreatedEvent occured ########################## ");
        this.id = event.getId();
        this.name = event.getName();
        this.address = event.getAddress();
        this.email = event.getEmail();
        this.tel = event.getPhone();

    }



    @CommandHandler
    public void handle(UpdateCustomerCommand command){ //!!!! initialise l'etat de l'agregat
        System.out.println("CUSTOMER HANDLER EXECUTED");
        log.info("############# CommandHandler : AddCustomerCommand created ########################## ");
        AggregateLifecycle.apply(new CustomerUpdatedEvent(
               command.getId(),
                command.getName(),
                command.getAddress(),
                command.getEmail(),
                command.getPhone()
        ));
    }



    @EventSourcingHandler
    public void on(CustomerUpdatedEvent event){
        System.out.println("EVENT SOURCING HANDLER EXECUTED");
        log.info("############# EventSourcingHandler : CustomerUpdatedEvent occured ########################## ");
        this.name = event.getName();
        this.address = event.getAddress();
        this.email = event.getEmail();
        this.tel = event.getPhone();

    }


    @CommandHandler
    public void handle(DeleteCustomerCommand command){ //!!!! initialise l'etat de l'agregat
        System.out.println("CUSTOMER HANDLER EXECUTED");
        log.info("############# CommandHandler : DeleteCustomerCommand created ########################## ");
        AggregateLifecycle.apply(new CustomerDeletedEvent(
                command.getId()
        ));
    }



    @EventSourcingHandler
    public void on(CustomerDeletedEvent event){
        System.out.println("EVENT SOURCING HANDLER EXECUTED");
        log.info("############# EventSourcingHandler : CustomerDeletedEvent occured ########################## ");
        AggregateLifecycle.markDeleted();

    }

}
