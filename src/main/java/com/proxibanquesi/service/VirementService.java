package com.proxibanquesi.service;

import com.proxibanquesi.dto.VirementRequest;
import com.proxibanquesi.dto.VirementResponse;
import com.proxibanquesi.entity.*;
import com.proxibanquesi.exception.ResourceNotFoundException;
import com.proxibanquesi.repository.CompteRepository;
import com.proxibanquesi.repository.OperationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class VirementService {

    private final CompteRepository compteRepository;
    private final OperationRepository operationRepository;

    // @Transactional est INDISPENSABLE ici :
    // Si le débit réussit mais que le crédit échoue (ex: coupure réseau),
    // la transaction est annulée → on ne perd pas d'argent
    @Transactional
    public VirementResponse effectuerVirement(VirementRequest request) {

        // 1. Vérifier que le montant est valide
        if (request.getMontant() <= 0) {
            throw new IllegalArgumentException("Le montant doit être supérieur à 0");
        }

        // 2. Récupérer les deux comptes
        Compte source = compteRepository.findByNumero(request.getNumeroCompteSource())
                .orElseThrow(() -> new ResourceNotFoundException("Compte source introuvable : " + request.getNumeroCompteSource()));

        Compte destination = compteRepository.findByNumero(request.getNumeroCompteDestination())
                .orElseThrow(() -> new ResourceNotFoundException("Compte destination introuvable : " + request.getNumeroCompteDestination()));

        // 3. Vérifier le solde disponible (tenant compte du découvert si compte courant)
        double soldeDisponible = source.getSolde();
        if (source instanceof CompteCourant cc) {
            soldeDisponible += cc.getDecouvertAutorise();
        }
        if (soldeDisponible < request.getMontant()) {
            throw new IllegalArgumentException("Solde insuffisant pour effectuer le virement");
        }

        // 4. Débiter la source
        source.setSolde(source.getSolde() - request.getMontant());
        compteRepository.save(source);
        enregistrerOperation(source, request.getMontant(), TypeOperation.VIREMENT);

        // 5. Créditer la destination
        destination.setSolde(destination.getSolde() + request.getMontant());
        compteRepository.save(destination);
        enregistrerOperation(destination, request.getMontant(), TypeOperation.VIREMENT);

        return new VirementResponse("Virement effectué avec succès", source.getSolde());
    }

    private void enregistrerOperation(Compte compte, double montant, TypeOperation type) {
        Operation op = new Operation();
        op.setMontant(montant);
        op.setDate(LocalDate.now());
        op.setType(type);
        op.setCompte(compte);
        operationRepository.save(op);
    }
}
