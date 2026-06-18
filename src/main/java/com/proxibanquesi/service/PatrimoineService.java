package com.proxibanquesi.service;

import com.proxibanquesi.dto.PatrimoineDTO;
import com.proxibanquesi.dto.SimulationPlacementDTO;
import com.proxibanquesi.entity.Client;
import com.proxibanquesi.entity.Compte;
import com.proxibanquesi.exception.ResourceNotFoundException;
import com.proxibanquesi.repository.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PatrimoineService {

    private final ClientRepository clientRepository;

    public PatrimoineDTO calculerPatrimoine(Long clientId) {
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new ResourceNotFoundException("Client non trouvé : " + clientId));

        List<Compte> comptes = client.getComptes();

        // On additionne tous les soldes avec un Stream
        // C'est une opération de réduction : on parcourt la liste et on accumule
        double total = comptes.stream()
                .mapToDouble(Compte::getSolde)
                .sum();

        return new PatrimoineDTO(
                client.getId(),
                client.getNom() + " " + client.getPrenom(),
                total,
                comptes.size()
        );
    }

    // Formule des intérêts composés : capital * (1 + taux/100)^années
    // Ex: 10 000€ à 3% pendant 5 ans → 10 000 * 1.03^5 = 11 592,74€
    public SimulationPlacementDTO simulerPlacement(double montant, double taux, int annees) {
        if (montant <= 0 || taux <= 0 || annees <= 0) {
            throw new IllegalArgumentException("Tous les paramètres doivent être positifs");
        }
        double montantFinal = montant * Math.pow(1 + taux / 100, annees);
        return new SimulationPlacementDTO(montant, taux, annees, Math.round(montantFinal * 100.0) / 100.0);
    }
}
