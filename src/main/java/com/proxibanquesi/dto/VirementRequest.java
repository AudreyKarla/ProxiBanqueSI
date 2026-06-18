package com.proxibanquesi.dto;

import lombok.Data;

// Objet reçu dans le corps (body) d'une requête POST /virements
@Data
public class VirementRequest {
    private String numeroCompteSource;      // Compte qui envoie l'argent
    private String numeroCompteDestination; // Compte qui reçoit l'argent
    private double montant;
}
