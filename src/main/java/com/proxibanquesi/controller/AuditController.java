package com.proxibanquesi.controller;

import com.proxibanquesi.dto.AuditResultDTO;
import com.proxibanquesi.service.AuditService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/audit")
@RequiredArgsConstructor
public class AuditController {

    private final AuditService auditService;

    // GET /api/audit/agence/1
    @GetMapping("/agence/{agenceId}")
    public AuditResultDTO auditerAgence(@PathVariable Long agenceId) {
        return auditService.auditerAgence(agenceId);
    }
}
