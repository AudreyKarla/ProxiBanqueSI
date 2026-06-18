package com.proxibanquesi.repository;

import com.proxibanquesi.entity.Carte;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CarteRepository extends JpaRepository<Carte, Long> {

    Optional<Carte> findByNumero(String numero);
    Optional<Carte> findByCompteId(Long compteId);
}
