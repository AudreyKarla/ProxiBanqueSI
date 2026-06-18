package com.proxibanquesi.repository;

import com.proxibanquesi.entity.Agence;
import org.springframework.data.jpa.repository.JpaRepository;

// JpaRepository<Agence, Long> = repository pour l'entité Agence, dont la clé primaire est de type Long
// On hérite gratuitement de : save(), findById(), findAll(), deleteById(), count()...
// Aucune implémentation nécessaire : Spring Data génère le code SQL au démarrage
public interface AgenceRepository extends JpaRepository<Agence, Long> {
}
