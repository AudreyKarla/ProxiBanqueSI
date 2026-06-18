package com.proxibanquesi.entity;

import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Entity
@Data
@EqualsAndHashCode(callSuper = true)
public class CompteEpargne extends Compte {

    // Taux d'intérêt annuel (ex: 3.0 = 3%)
    private double taux;
}
