package com.proxibanquesi.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.List;

// Résultat de l'audit d'une agence
@Data
@AllArgsConstructor
public class AuditResultDTO {
    private Long agenceId;
    private String nomAgence;
    private int nombreComptesNegatifs;       // Comptes dont le solde < 0
    private int nombreDepassementsDecouvert; // Comptes courants dépassant leur découvert autorisé
    private double soldeMoyenAgence;         // Solde moyen de tous les comptes de l'agence
    private List<String> numerosComptesProblematiques; // Pour identifier rapidement les comptes à risque
}
