package org.example.customerservice.dtos;


public record AddNewCustomerRequestDTO(
        String nom,
        String adresse,
        String email,
        String tel
) {
}
