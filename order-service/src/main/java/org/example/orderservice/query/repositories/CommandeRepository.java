package org.example.orderservice.query.repositories;

import org.apache.hc.core5.reactor.Command;
import org.example.orderservice.query.entities.Commande;
import org.example.orderservice.query.entities.LigneCommande;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface  CommandeRepository extends JpaRepository<Commande, String> {
}
