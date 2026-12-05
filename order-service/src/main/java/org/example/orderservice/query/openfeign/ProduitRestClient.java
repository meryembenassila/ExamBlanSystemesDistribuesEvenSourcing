package org.example.orderservice.query.openfeign;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

import org.example.orderservice.query.model.ProductStatus;
import org.example.orderservice.query.model.Produit;
import org.springframework.cloud.openfeign.FeignClient;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@FeignClient(name ="inventory-service")

public interface ProduitRestClient {
    @CircuitBreaker(name = "produit", fallbackMethod = "getDefaultProduit")
    @GetMapping("/inventory/query/produits/{id}")
    Produit getProduitById(@PathVariable String id );

    default Produit getDefaultProduit( String id,Exception e ) {
        return new Produit(id, "NoName",0 ,0, ProductStatus.ABNDON,null);
    }

}
