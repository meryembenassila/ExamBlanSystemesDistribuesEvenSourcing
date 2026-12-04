package org.example.inventoryservice.query.handlers;



import org.axonframework.queryhandling.QueryHandler;

import org.example.inventoryservice.query.queries.GetAllCategoryQuery;
import org.example.inventoryservice.query.queries.GetCategoryQuery;
import org.example.inventoryservice.query.entities.Category;
import org.example.inventoryservice.query.repositories.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;


@Component
public class CategoryQueryHandler {

    @Autowired
    CategoryRepository CategoryRepository;

    @QueryHandler
    public List<Category> on(GetAllCategoryQuery getAllAccountsQuery){
        return CategoryRepository.findAll();
    }

    @QueryHandler
    public Category on(GetCategoryQuery getCategoryQuery){
        Category Category = CategoryRepository.findById(getCategoryQuery.getId()).orElse(null);
        if(Category == null ) throw new RuntimeException("Category not found");
        return Category;
    }
}
