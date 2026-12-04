package org.example.inventoryservice.query.repositories;

import org.example.inventoryservice.query.entities.Category;
import org.example.inventoryservice.query.entities.Produit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Locale;

public interface CategoryRepository extends JpaRepository<Category,String> {
}
