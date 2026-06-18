package com.proxibanquesi.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Entity
@Data
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String prenom;
    private String telephone;
    private String email;
    private String adresse;

    // Chaque client est suivi par un conseiller
    @ManyToOne
    @JoinColumn(name = "conseiller_id")
    private Conseiller conseiller;

    // Un client peut avoir plusieurs comptes (courant, épargne...)
    @OneToMany(mappedBy = "client", cascade = CascadeType.ALL)
    private List<Compte> comptes;
}
