package com.proxibanquesi.service;

import com.proxibanquesi.entity.*;
import com.proxibanquesi.exception.ResourceNotFoundException;
import com.proxibanquesi.repository.ClientRepository;
import com.proxibanquesi.repository.CompteRepository;
import com.proxibanquesi.repository.OperationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CompteService {

    private final CompteRepository compteRepository;
    private final ClientRepository clientRepository;
    private final OperationRepository operationRepository;

    public List<Compte> findByClient(Long clientId) {
        return compteRepository.findByClientId(clientId);
    }

    public Compte findById(Long id) {
        return compteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Compte non trouvé : " + id));
    }

    // Ouvrir un compte courant
    public CompteCourant ouvrirCompteCourant(Long clientId, double decouvertAutorise) {
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new ResourceNotFoundException("Client non trouvé : " + clientId));

        CompteCourant compte = new CompteCourant();
        compte.setNumero(genererNumero());
        compte.setSolde(0);
        compte.setDateOuverture(LocalDate.now());
        compte.setClient(client);
        compte.setDecouvertAutorise(decouvertAutorise);

        return compteRepository.save(compte);
    }

    // Ouvrir un compte épargne
    public CompteEpargne ouvrirCompteEpargne(Long clientId, double taux) {
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new ResourceNotFoundException("Client non trouvé : " + clientId));

        CompteEpargne compte = new CompteEpargne();
        compte.setNumero(genererNumero());
        compte.setSolde(0);
        compte.setDateOuverture(LocalDate.now());
        compte.setClient(client);
        compte.setTaux(taux);

        return compteRepository.save(compte);
    }

    // @Transactional garantit que si une erreur survient au milieu, tout est annulé (rollback)
    // Essentiel pour les opérations qui modifient le solde
    @Transactional
    public Compte crediter(Long compteId, double montant) {
        if (montant <= 0) throw new IllegalArgumentException("Le montant doit être positif");

        Compte compte = findById(compteId);
        compte.setSolde(compte.getSolde() + montant);
        enregistrerOperation(compte, montant, TypeOperation.CREDIT);
        return compteRepository.save(compte);
    }

    @Transactional
    public Compte debiter(Long compteId, double montant) {
        if (montant <= 0) throw new IllegalArgumentException("Le montant doit être positif");

        Compte compte = findById(compteId);

        // Règle métier : vérifier le découvert autorisé pour les comptes courants
        if (compte instanceof CompteCourant cc) {
            if (compte.getSolde() - montant < -cc.getDecouvertAutorise()) {
                throw new IllegalArgumentException("Découvert autorisé dépassé");
            }
        } else if (compte.getSolde() < montant) {
            throw new IllegalArgumentException("Solde insuffisant");
        }

        compte.setSolde(compte.getSolde() - montant);
        enregistrerOperation(compte, montant, TypeOperation.DEBIT);
        return compteRepository.save(compte);
    }

    public void fermer(Long compteId) {
        Compte compte = findById(compteId);
        if (compte.getSolde() != 0) {
            throw new IllegalArgumentException("Impossible de fermer un compte avec un solde non nul");
        }
        compteRepository.delete(compte);
    }

    // Méthode privée : enregistre l'opération dans l'historique
    private void enregistrerOperation(Compte compte, double montant, TypeOperation type) {
        Operation op = new Operation();
        op.setMontant(montant);
        op.setDate(LocalDate.now());
        op.setType(type);
        op.setCompte(compte);
        operationRepository.save(op);
    }

    // Génère un numéro de compte unique
    private String genererNumero() {
        return "FR" + UUID.randomUUID().toString().replace("-", "").substring(0, 10).toUpperCase();
    }
}
