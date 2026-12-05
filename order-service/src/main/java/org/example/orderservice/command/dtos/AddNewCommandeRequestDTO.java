package org.example.orderservice.command.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.example.orderservice.query.entities.LigneCommande;
import org.example.orderservice.query.entities.StatusComande;

import java.util.Date;
import java.util.List;

@AllArgsConstructor
@Getter

public class AddNewCommandeRequestDTO {






    private Date datelivraison ;
    private String adresselivraison ;


    private String idclient;
    private List<LigneCommandeDTO> ligneCommandesdto;
}
