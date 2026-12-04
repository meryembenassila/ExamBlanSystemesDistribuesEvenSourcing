package org.example.customerservice.dtos;

public record UpdateCustomerDTO(
        String nom,
        String adresse,
        String email,
        String tel
) {
}