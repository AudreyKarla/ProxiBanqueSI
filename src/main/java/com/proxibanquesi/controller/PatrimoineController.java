package com.proxibanquesi.controller;

import com.proxibanquesi.dto.PatrimoineDTO;
import com.proxibanquesi.dto.SimulationPlacementDTO;
import com.proxibanquesi.service.PatrimoineService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/patrimoine")
@RequiredArgsConstructor
public class PatrimoineController {

    private final PatrimoineService patrimoineService;

    // GET /api/patrimoine/client/1
    @GetMapping("/client/{clientId}")
    public PatrimoineDTO calculer(@PathVariable Long clientId) {
        return patrimoineService.calculerPatrimoine(clientId);
    }

    // GET /api/patrimoine/simulation?montant=10000&taux=3&annees=5
    @GetMapping("/simulation")
    public SimulationPlacementDTO simuler(
            @RequestParam double montant,
            @RequestParam double taux,
            @RequestParam int annees) {
        return patrimoineService.simulerPlacement(montant, taux, annees);
    }
}
