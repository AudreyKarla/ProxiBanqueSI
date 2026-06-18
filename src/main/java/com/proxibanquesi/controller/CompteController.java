package com.proxibanquesi.controller;

import com.proxibanquesi.entity.Compte;
import com.proxibanquesi.service.CompteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/comptes")
@RequiredArgsConstructor
public class CompteController {

    private final CompteService compteService;

    @GetMapping("/client/{clientId}")
    public List<Compte> findByClient(@PathVariable Long clientId) {
        return compteService.findByClient(clientId);
    }

    @GetMapping("/{id}")
    public Compte findById(@PathVariable Long id) {
        return compteService.findById(id);
    }

    // POST /api/comptes/courant?clientId=1&decouvert=500
    // @RequestParam extrait les paramètres de l'URL (query string)
    @PostMapping("/courant")
    public ResponseEntity<Compte> ouvrirCourant(
            @RequestParam Long clientId,
            @RequestParam(defaultValue = "0") double decouvert) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(compteService.ouvrirCompteCourant(clientId, decouvert));
    }

    // POST /api/comptes/epargne?clientId=1&taux=3.0
    @PostMapping("/epargne")
    public ResponseEntity<Compte> ouvrirEpargne(
            @RequestParam Long clientId,
            @RequestParam double taux) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(compteService.ouvrirCompteEpargne(clientId, taux));
    }

    // PUT /api/comptes/5/crediter avec body {"montant": 500}
    @PutMapping("/{id}/crediter")
    public Compte crediter(@PathVariable Long id, @RequestBody Map<String, Double> body) {
        return compteService.crediter(id, body.get("montant"));
    }

    @PutMapping("/{id}/debiter")
    public Compte debiter(@PathVariable Long id, @RequestBody Map<String, Double> body) {
        return compteService.debiter(id, body.get("montant"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> fermer(@PathVariable Long id) {
        compteService.fermer(id);
        return ResponseEntity.noContent().build();
    }
}
