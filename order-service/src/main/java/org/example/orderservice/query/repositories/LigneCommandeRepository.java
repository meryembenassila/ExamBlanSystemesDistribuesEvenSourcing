package org.example.orderservice.query.repositories;

import org.example.orderservice.query.entities.Commande;
import org.example.orderservice.query.entities.LigneCommande;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface  LigneCommandeRepository extends JpaRepository<LigneCommande, String> {
    List<LigneCommande> findByCommandeId(String commandId);
}
