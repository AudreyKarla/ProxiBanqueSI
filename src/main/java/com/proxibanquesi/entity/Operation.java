package com.proxibanquesi.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Data
public class Operation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double montant;
    private LocalDate date;

    @Enumerated(EnumType.STRING)
    private TypeOperation type;

    // Plusieurs opérations appartiennent à un seul compte
    @ManyToOne
    @JoinColumn(name = "compte_id")
    private Compte compte;
}
