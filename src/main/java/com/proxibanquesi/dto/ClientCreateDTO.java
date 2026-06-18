package com.proxibanquesi.dto;

import lombok.Data;

// DTO dédié à la création d'un client (POST /clients)
// Séparé de ClientDTO car à la création on n'a pas encore d'id
@Data
public class ClientCreateDTO {
    private String nom;
    private String prenom;
    private String telephone;
    private String email;
    private String adresse;
    private Long conseillerId; // Conseiller à qui rattacher le client
}
