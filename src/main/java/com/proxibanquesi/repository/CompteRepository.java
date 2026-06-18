package com.proxibanquesi.repository;

import com.proxibanquesi.entity.Compte;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface CompteRepository extends JpaRepository<Compte, Long> {

    // Trouver un compte par son numéro (pour les virements par exemple)
    Optional<Compte> findByNumero(String numero);

    // Tous les comptes d'un client
    List<Compte> findByClientId(Long clientId);
}
