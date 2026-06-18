package com.proxibanquesi.dto;

import lombok.Data;

// DTO (Data Transfer Object) = objet utilisé pour transporter les données entre couches
// Pourquoi ne pas renvoyer l'entité directement ?
//   1. Sécurité : on ne veut pas exposer certains champs (ex: mot de passe)
//   2. Éviter les boucles infinies JSON (Client -> Compte -> Client -> ...)
//   3. Découplage : l'entité peut changer sans impacter l'API
@Data
public class ClientDTO {
    private Long id;
    private String nom;
    private String prenom;
    private String telephone;
    private String email;
    private String adresse;
    private Long conseillerId; // On expose seulement l'id du conseiller, pas tout l'objet
}
