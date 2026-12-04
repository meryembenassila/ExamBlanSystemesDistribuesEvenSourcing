package org.example.inventoryservice.agregate;

import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;
import org.example.inventoryservice.command.commands.AddCategoryCommand;
import org.example.inventoryservice.command.commands.DeleteCategoryCommand;
import org.example.inventoryservice.command.commands.UpdateCategoryCommand;
import org.example.inventoryservice.events.CategoryCreatedEvent;
import org.example.inventoryservice.events.CategoryDeletedEvent;
import org.example.inventoryservice.events.CategoryUpdatedEvent;


@Aggregate
@Slf4j
public class CategoryAggregate {
    @AggregateIdentifier

   private String id ;
    private String name;
    private String description;




    //pour Axon
    public CategoryAggregate(){};


    @CommandHandler
    public CategoryAggregate(AddCategoryCommand command){ //!!!! initialise l'etat de l'agregat
        System.out.println("CATEGORY HANDLER EXECUTED");
        log.info("############# CommandHandler : AddCategoryCommand created ########################## ");
        AggregateLifecycle.apply(new CategoryCreatedEvent(
                command.getId(),
                command.getName(),
              command.getDesciption()
        ));
    }



    @EventSourcingHandler
    public void on(CategoryCreatedEvent event){
        System.out.println("EVENT SOURCING HANDLER EXECUTED");
        log.info("############# EventSourcingHandler : CategoryCreatedEvent occured ########################## ");
        this.id = event.getId();
        this.name = event.getName();
       this.description=event.getDesciption();


    }



    @CommandHandler
    public void handle(UpdateCategoryCommand command){ //!!!! initialise l'etat de l'agregat
        System.out.println("CATEGORY HANDLER EXECUTED");
        log.info("############# CommandHandler : AddCategoryCommand created ########################## ");
        AggregateLifecycle.apply(new CategoryUpdatedEvent(
                command.getId(),
                command.getName(),
               command.getDesciption()
        ));
    }



    @EventSourcingHandler
    public void on(CategoryUpdatedEvent event){
        System.out.println("EVENT SOURCING HANDLER EXECUTED");
        log.info("############# EventSourcingHandler : CategoryUpdatedEvent occured ########################## ");
        this.id = event.getId();
        this.name = event.getName();
        this.description=event.getDesciption();

    }


    @CommandHandler
    public void handle(DeleteCategoryCommand command){ //!!!! initialise l'etat de l'agregat
        System.out.println("CATEGORY HANDLER EXECUTED");
        log.info("############# CommandHandler : DeleteCategoryCommand created ########################## ");
        AggregateLifecycle.apply(new CategoryDeletedEvent(
                command.getId()
        ));
    }



    @EventSourcingHandler
    public void on(CategoryDeletedEvent event){
        System.out.println("EVENT SOURCING HANDLER EXECUTED");
        log.info("############# EventSourcingHandler : CategoryDeletedEvent occured ########################## ");
        AggregateLifecycle.markDeleted();

    }
}
