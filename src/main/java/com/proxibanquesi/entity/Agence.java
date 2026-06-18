package com.proxibanquesi.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Entity
// @Data génère automatiquement getters, setters, toString, equals, hashCode (Lombok)
@Data
public class Agence {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // IDENTITY = la base de données génère l'id automatiquement (auto-increment)
    private Long id;

    private String nom;
    private String adresse;
    private String telephone;

    // Une agence possède plusieurs conseillers
    // mappedBy = "agence" indique que c'est la colonne "agence_id" dans la table Conseiller qui gère la relation
    // CascadeType.ALL : toute opération sur Agence (save, delete...) se propage aux conseillers
    @OneToMany(mappedBy = "agence", cascade = CascadeType.ALL)
    private List<Conseiller> conseillers;
}
