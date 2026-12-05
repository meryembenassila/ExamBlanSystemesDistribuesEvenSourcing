package org.example.orderservice.query.openfeign;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

import org.example.orderservice.query.model.Client;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "customer-service")
public interface CustomerRestClient {

    @CircuitBreaker(name = "client", fallbackMethod = "getDefaultClient")
    @GetMapping("/customers/query/customers/{id}")
    Client getClientById(@PathVariable("id") String id);

    default Client getDefaultClient(String id, Exception e) {
        System.out.println("Feign Error: " + e.getMessage());
        return new Client(id, "NoName", "Noadress", "NoEmail", "Nophone");
    }
}
