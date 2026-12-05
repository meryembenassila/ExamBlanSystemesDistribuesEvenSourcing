package org.example.orderservice.query.entities;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.orderservice.query.model.Client;

import java.util.Date;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data

public class Commande {
    @Id
    private String id ;
    private Date datecommande ;
    private Date datelivraison ;
    private String adresselivraison ;
    private StatusComande statusComande ;


    private String idclient;
    @Transient
    private Client client;


    @OneToMany(mappedBy = "commande")
    @JsonIgnore
    private List<LigneCommande> ligneCommandes;


}
