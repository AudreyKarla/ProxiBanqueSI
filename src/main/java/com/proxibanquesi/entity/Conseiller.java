package com.proxibanquesi.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Entity
@Data
public class Conseiller {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String prenom;
    private String email;

    // Plusieurs conseillers appartiennent à une seule agence
    // @JoinColumn crée la colonne "agence_id" dans la table Conseiller (clé étrangère)
    @ManyToOne
    @JoinColumn(name = "agence_id")
    private Agence agence;

    // Un conseiller gère plusieurs clients
    @OneToMany(mappedBy = "conseiller", cascade = CascadeType.ALL)
    private List<Client> clients;
}
