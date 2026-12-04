package org.example.inventoryservice.query.repositories;

import org.example.inventoryservice.query.entities.Produit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProduitRepository extends JpaRepository<Produit,String> {
}
