package com.proxibanquesi.repository;

import com.proxibanquesi.entity.Conseiller;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ConseillerRepository extends JpaRepository<Conseiller, Long> {

    // Spring Data génère automatiquement le SQL à partir du nom de la méthode :
    // "findBy" + "AgenceId" → SELECT * FROM conseiller WHERE agence_id = ?
    List<Conseiller> findByAgenceId(Long agenceId);
}
