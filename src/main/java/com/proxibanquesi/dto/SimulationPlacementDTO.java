package com.proxibanquesi.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

// Résultat d'une simulation : combien rapportera une somme placée à un taux donné sur N années
@Data
@AllArgsConstructor
public class SimulationPlacementDTO {
    private double montantInitial;
    private double taux;          // En pourcentage, ex: 3.0
    private int dureeAnnees;
    private double montantFinal;  // montantInitial * (1 + taux/100)^dureeAnnees
}
