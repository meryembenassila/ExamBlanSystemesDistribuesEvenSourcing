package org.example.inventoryservice.agregate;

import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;
import org.example.inventoryservice.command.commands.AddProductCommand;
import org.example.inventoryservice.command.commands.DeleteProductCommand;
import org.example.inventoryservice.command.commands.UpdateProductCommand;
import org.example.inventoryservice.enums.ProductStatus;
import org.example.inventoryservice.events.ProductCreatedEvent;
import org.example.inventoryservice.events.ProductDeletedEvent;
import org.example.inventoryservice.events.ProductUpdatedEvent;

@Aggregate
@Slf4j
public class ProductAggregate {
    @AggregateIdentifier
    
    private String id;
    private String name;
    private double price;
    private  int quantity;
    private ProductStatus status;
    private String categoryId;


    //pour Axon
    public ProductAggregate(){};


    @CommandHandler
    public ProductAggregate(AddProductCommand command){ //!!!! initialise l'etat de l'agregat
        System.out.println("PRODUCT HANDLER EXECUTED");
        log.info("############# CommandHandler : AddProductCommand created ########################## ");
        AggregateLifecycle.apply(new ProductCreatedEvent(
                command.getId(),
                command.getName(),
                command.getPrice(),
                command.getQuantity(),
                command.getStatus(),
                command.getCategoryId()
        ));
    }



    @EventSourcingHandler
    public void on(ProductCreatedEvent event){
        System.out.println("EVENT SOURCING HANDLER EXECUTED");
        log.info("############# EventSourcingHandler : ProductCreatedEvent occured ########################## ");
        this.id = event.getId();
        this.name = event.getName();
        this.quantity=event.getQuantity();
        this.price= event.getPrice();
        this.categoryId=event.getCategoryId();
        this.status=event.getStatus();


    }



    @CommandHandler
    public void handle(UpdateProductCommand command){ //!!!! initialise l'etat de l'agregat
        System.out.println("PRODUCT HANDLER EXECUTED");
        log.info("############# CommandHandler : AddProductCommand created ########################## ");
        AggregateLifecycle.apply(new ProductUpdatedEvent(
                command.getId(),
                command.getName(),
                command.getPrice(),
                command.getQuantity(),
                command.getStatus(),
                command.getCategoryId()
        ));
    }



    @EventSourcingHandler
    public void on(ProductUpdatedEvent event){
        System.out.println("EVENT SOURCING HANDLER EXECUTED");
        log.info("############# EventSourcingHandler : ProductUpdatedEvent occured ########################## ");
        this.name = event.getName();
        this.quantity=event.getQuantity();
        this.price= event.getPrice();
        this.categoryId=event.getCategoryId();
        this.status=event.getStatus();

    }


    @CommandHandler
    public void handle(DeleteProductCommand command){ //!!!! initialise l'etat de l'agregat
        System.out.println("PRODUCT HANDLER EXECUTED");
        log.info("############# CommandHandler : DeleteProductCommand created ########################## ");
        AggregateLifecycle.apply(new ProductDeletedEvent(
                command.getId()
        ));
    }



    @EventSourcingHandler
    public void on(ProductDeletedEvent event){
        System.out.println("EVENT SOURCING HANDLER EXECUTED");
        log.info("############# EventSourcingHandler : ProductDeletedEvent occured ########################## ");
        AggregateLifecycle.markDeleted();

    }
}
