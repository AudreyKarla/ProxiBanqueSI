package com.proxibanquesi.entity;

// Enum = ensemble de valeurs fixes et connues à l'avance
// On utilise un Enum pour le type de carte car les valeurs ne changent pas
// et on veut éviter les erreurs de frappe (ex: "VISA_PRIEMER")
public enum TypeCarte {
    VISA_ELECTRON,   // Carte de débit classique
    VISA_PREMIER     // Carte haut de gamme avec services premium
}
