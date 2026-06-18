package com.proxibanquesi.repository;

import com.proxibanquesi.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ClientRepository extends JpaRepository<Client, Long> {

    // Récupère tous les clients d'un conseiller donné
    List<Client> findByConseillerId(Long conseillerId);

    // Recherche par nom (utile pour une fonctionnalité de recherche)
    List<Client> findByNomContainingIgnoreCase(String nom);
}
