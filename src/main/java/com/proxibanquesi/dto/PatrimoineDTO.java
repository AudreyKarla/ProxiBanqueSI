package com.proxibanquesi.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

// Résultat du calcul du patrimoine d'un client
@Data
@AllArgsConstructor
public class PatrimoineDTO {
    private Long clientId;
    private String nomClient;
    private double totalPatrimoine; // Somme de tous les soldes de ses comptes
    private int nombreComptes;
}
