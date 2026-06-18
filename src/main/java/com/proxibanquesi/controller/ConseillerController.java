package com.proxibanquesi.controller;

import com.proxibanquesi.entity.Conseiller;
import com.proxibanquesi.service.ConseillerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/conseillers")
@RequiredArgsConstructor
public class ConseillerController {

    private final ConseillerService conseillerService;

    @GetMapping
    public List<Conseiller> findAll() {
        return conseillerService.findAll();
    }

    @GetMapping("/{id}")
    public Conseiller findById(@PathVariable Long id) {
        return conseillerService.findById(id);
    }

    @GetMapping("/agence/{agenceId}")
    public List<Conseiller> findByAgence(@PathVariable Long agenceId) {
        return conseillerService.findByAgence(agenceId);
    }

    @PostMapping
    public ResponseEntity<Conseiller> create(@RequestBody Conseiller conseiller) {
        return ResponseEntity.status(HttpStatus.CREATED).body(conseillerService.save(conseiller));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        conseillerService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
