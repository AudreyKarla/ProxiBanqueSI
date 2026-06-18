package com.proxibanquesi.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.util.List;

// @Inheritance(strategy = JOINED) : CompteCourant et CompteEpargne ont leur propre table
// qui se joint à la table Compte via l'id. C'est la stratégie la plus propre car elle
// évite les colonnes nulles (vs SINGLE_TABLE) et la duplication (vs TABLE_PER_CLASS).
@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@Data
public class Compte {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // @Column(unique = true) garantit qu'aucun deux comptes ne peuvent avoir le même numéro
    @Column(unique = true, nullable = false)
    private String numero;

    private double solde;
    private LocalDate dateOuverture;

    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;

    // Un compte possède plusieurs opérations (historique)
    @OneToMany(mappedBy = "compte", cascade = CascadeType.ALL)
    private List<Operation> operations;

    // Un compte est lié à une seule carte
    // mappedBy = "compte" : c'est Carte qui gère la relation (elle a la clé étrangère)
    @OneToOne(mappedBy = "compte", cascade = CascadeType.ALL)
    private Carte carte;
}
