package com.proxibanquesi.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Carte {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String numero;

    // @Enumerated(STRING) stocke "VISA_ELECTRON" dans la base plutôt qu'un entier (0, 1)
    // C'est plus lisible en base et plus robuste si on réordonne l'Enum
    @Enumerated(EnumType.STRING)
    private TypeCarte type;

    // Une carte est liée à un seul compte
    // @JoinColumn : crée la colonne compte_id dans la table Carte
    @OneToOne
    @JoinColumn(name = "compte_id")
    private Compte compte;
}
