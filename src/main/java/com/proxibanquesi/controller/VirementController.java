package com.proxibanquesi.controller;

import com.proxibanquesi.dto.VirementRequest;
import com.proxibanquesi.dto.VirementResponse;
import com.proxibanquesi.service.VirementService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/virements")
@RequiredArgsConstructor
public class VirementController {

    private final VirementService virementService;

    // POST /api/virements
    // Body JSON : {"numeroCompteSource": "FR...", "numeroCompteDestination": "FR...", "montant": 200}
    @PostMapping
    public VirementResponse effectuer(@RequestBody VirementRequest request) {
        return virementService.effectuerVirement(request);
    }
}
