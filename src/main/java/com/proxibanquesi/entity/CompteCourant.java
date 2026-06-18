package com.proxibanquesi.entity;

import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;

// Hérite de Compte : récupère tous ses attributs (id, solde, numéro...)
// @EqualsAndHashCode(callSuper = true) inclut les champs du parent dans equals/hashCode
@Entity
@Data
@EqualsAndHashCode(callSuper = true)
public class CompteCourant extends Compte {

    // Règle métier : un compte courant peut être à découvert jusqu'à ce montant
    private double decouvertAutorise;
}
