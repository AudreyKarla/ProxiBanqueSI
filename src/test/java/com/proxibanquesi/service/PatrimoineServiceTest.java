package com.proxibanquesi.service;

import com.proxibanquesi.dto.PatrimoineDTO;
import com.proxibanquesi.dto.SimulationPlacementDTO;
import com.proxibanquesi.entity.Client;
import com.proxibanquesi.entity.CompteCourant;
import com.proxibanquesi.entity.CompteEpargne;
import com.proxibanquesi.exception.ResourceNotFoundException;
import com.proxibanquesi.repository.ClientRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PatrimoineServiceTest {

    @Mock
    private ClientRepository clientRepository;

    @InjectMocks
    private PatrimoineService patrimoineService;

    @Test
    void calculerPatrimoine_clientAvecDeuxComptes_retourneSomme() {
        // GIVEN : un client avec un compte courant (1000€) et un livret A (2000€)
        Client client = new Client();
        client.setId(1L);
        client.setNom("Dupont");
        client.setPrenom("Marie");

        CompteCourant cc = new CompteCourant();
        cc.setSolde(1000.0);

        CompteEpargne ce = new CompteEpargne();
        ce.setSolde(2000.0);

        client.setComptes(List.of(cc, ce));

        when(clientRepository.findById(1L)).thenReturn(Optional.of(client));

        // WHEN
        PatrimoineDTO result = patrimoineService.calculerPatrimoine(1L);

        // THEN : le patrimoine total doit être 3000€
        assertThat(result.getTotalPatrimoine()).isEqualTo(3000.0);
        assertThat(result.getNombreComptes()).isEqualTo(2);
        assertThat(result.getNomClient()).isEqualTo("Dupont Marie");
    }

    @Test
    void calculerPatrimoine_clientInexistant_leveException() {
        when(clientRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> patrimoineService.calculerPatrimoine(99L))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    void simulerPlacement_calculCorrect() {
        // 10 000€ à 3% pendant 5 ans = 10 000 * 1.03^5 = 11 592.74€
        SimulationPlacementDTO result = patrimoineService.simulerPlacement(10000, 3, 5);

        assertThat(result.getMontantInitial()).isEqualTo(10000.0);
        assertThat(result.getMontantFinal()).isEqualTo(11592.74);
    }

    @Test
    void simulerPlacement_parametresNegatifs_leveException() {
        assertThatThrownBy(() -> patrimoineService.simulerPlacement(-1000, 3, 5))
                .isInstanceOf(IllegalArgumentException.class);

        assertThatThrownBy(() -> patrimoineService.simulerPlacement(1000, 0, 5))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
