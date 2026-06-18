package com.proxibanquesi.service;

import com.proxibanquesi.dto.VirementRequest;
import com.proxibanquesi.dto.VirementResponse;
import com.proxibanquesi.entity.CompteCourant;
import com.proxibanquesi.entity.Operation;
import com.proxibanquesi.exception.ResourceNotFoundException;
import com.proxibanquesi.repository.CompteRepository;
import com.proxibanquesi.repository.OperationRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class VirementServiceTest {

    @Mock
    private CompteRepository compteRepository;

    @Mock
    private OperationRepository operationRepository;

    @InjectMocks
    private VirementService virementService;

    private CompteCourant compteSource;
    private CompteCourant compteDestination;

    @BeforeEach
    void setUp() {
        compteSource = new CompteCourant();
        compteSource.setId(1L);
        compteSource.setNumero("FR001");
        compteSource.setSolde(1000.0);
        compteSource.setDecouvertAutorise(200.0);

        compteDestination = new CompteCourant();
        compteDestination.setId(2L);
        compteDestination.setNumero("FR002");
        compteDestination.setSolde(500.0);
        compteDestination.setDecouvertAutorise(0.0);
    }

    @Test
    void virement_nominal_debiteSourceEtCrediteDestination() {
        // GIVEN
        when(compteRepository.findByNumero("FR001")).thenReturn(Optional.of(compteSource));
        when(compteRepository.findByNumero("FR002")).thenReturn(Optional.of(compteDestination));
        when(compteRepository.save(any())).thenAnswer(i -> i.getArgument(0));
        when(operationRepository.save(any(Operation.class))).thenReturn(null);

        VirementRequest request = new VirementRequest();
        request.setNumeroCompteSource("FR001");
        request.setNumeroCompteDestination("FR002");
        request.setMontant(300.0);

        // WHEN
        VirementResponse response = virementService.effectuerVirement(request);

        // THEN : le solde source doit avoir diminué de 300
        assertThat(response.getNouveauSoldeSource()).isEqualTo(700.0);
        assertThat(compteDestination.getSolde()).isEqualTo(800.0);
        assertThat(response.getMessage()).contains("succès");

        // Vérifie que les deux comptes ont bien été sauvegardés
        verify(compteRepository, times(2)).save(any());
    }

    @Test
    void virement_montantNegatif_leveException() {
        VirementRequest request = new VirementRequest();
        request.setNumeroCompteSource("FR001");
        request.setNumeroCompteDestination("FR002");
        request.setMontant(-100.0);

        assertThatThrownBy(() -> virementService.effectuerVirement(request))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("supérieur à 0");
    }

    @Test
    void virement_soldeInsuffisant_leveException() {
        when(compteRepository.findByNumero("FR001")).thenReturn(Optional.of(compteSource));
        when(compteRepository.findByNumero("FR002")).thenReturn(Optional.of(compteDestination));

        VirementRequest request = new VirementRequest();
        request.setNumeroCompteSource("FR001");
        request.setNumeroCompteDestination("FR002");
        request.setMontant(2000.0); // Dépasse le solde + découvert autorisé (1000 + 200 = 1200)

        assertThatThrownBy(() -> virementService.effectuerVirement(request))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Solde insuffisant");
    }

    @Test
    void virement_compteSourceInexistant_leveResourceNotFoundException() {
        when(compteRepository.findByNumero("INEXISTANT")).thenReturn(Optional.empty());

        VirementRequest request = new VirementRequest();
        request.setNumeroCompteSource("INEXISTANT");
        request.setNumeroCompteDestination("FR002");
        request.setMontant(100.0);

        assertThatThrownBy(() -> virementService.effectuerVirement(request))
                .isInstanceOf(ResourceNotFoundException.class);
    }
}
