package com.proxibanquesi.service;

import com.proxibanquesi.dto.AuditResultDTO;
import com.proxibanquesi.entity.*;
import com.proxibanquesi.exception.ResourceNotFoundException;
import com.proxibanquesi.repository.AgenceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AuditService {

    private final AgenceRepository agenceRepository;

    public AuditResultDTO auditerAgence(Long agenceId) {
        Agence agence = agenceRepository.findById(agenceId)
                .orElseThrow(() -> new ResourceNotFoundException("Agence non trouvée : " + agenceId));

        int comptesNegatifs = 0;
        int depassementsDecouvert = 0;
        double sommeSoldes = 0;
        int nombreTotalComptes = 0;
        List<String> comptesProblematiques = new ArrayList<>();

        // Parcours hiérarchique : agence → conseillers → clients → comptes
        for (Conseiller conseiller : agence.getConseillers()) {
            for (Client client : conseiller.getClients()) {
                for (Compte compte : client.getComptes()) {
                    nombreTotalComptes++;
                    sommeSoldes += compte.getSolde();

                    if (compte.getSolde() < 0) {
                        comptesNegatifs++;
                        comptesProblematiques.add(compte.getNumero());
                    }

                    // instanceof pattern matching (Java 16+) : cast automatique si la condition est vraie
                    if (compte instanceof CompteCourant cc) {
                        if (compte.getSolde() < -cc.getDecouvertAutorise()) {
                            depassementsDecouvert++;
                        }
                    }
                }
            }
        }

        double soldeMoyen = nombreTotalComptes > 0 ? sommeSoldes / nombreTotalComptes : 0;

        return new AuditResultDTO(
                agenceId,
                agence.getNom(),
                comptesNegatifs,
                depassementsDecouvert,
                Math.round(soldeMoyen * 100.0) / 100.0,
                comptesProblematiques
        );
    }
}
