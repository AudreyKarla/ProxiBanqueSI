package com.proxibanquesi.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

// Objet renvoyé après un virement réussi
// @AllArgsConstructor génère un constructeur avec tous les champs (pratique pour créer rapidement)
@Data
@AllArgsConstructor
public class VirementResponse {
    private String message;
    private double nouveauSoldeSource;
}
