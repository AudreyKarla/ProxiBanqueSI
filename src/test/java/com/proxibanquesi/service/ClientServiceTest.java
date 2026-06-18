package com.proxibanquesi.service;

import com.proxibanquesi.dto.ClientCreateDTO;
import com.proxibanquesi.dto.ClientDTO;
import com.proxibanquesi.entity.Client;
import com.proxibanquesi.entity.Conseiller;
import com.proxibanquesi.exception.ResourceNotFoundException;
import com.proxibanquesi.repository.ClientRepository;
import com.proxibanquesi.repository.ConseillerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

// @ExtendWith(MockitoExtension.class) : active Mockito sans lancer Spring
// → les tests sont ultra-rapides car on ne démarre pas le serveur
// On isole le service en "mockant" ses dépendances (repository)
@ExtendWith(MockitoExtension.class)
class ClientServiceTest {

    // @Mock crée un faux objet qui simule le repository
    // On contrôle ce qu'il retourne avec when(...).thenReturn(...)
    @Mock
    private ClientRepository clientRepository;

    @Mock
    private ConseillerRepository conseillerRepository;

    // @InjectMocks crée une vraie instance de ClientService
    // et lui injecte les mocks ci-dessus
    @InjectMocks
    private ClientService clientService;

    private Client clientTest;
    private Conseiller conseillerTest;

    @BeforeEach
    void setUp() {
        // Prépare les données de test réutilisées dans chaque test
        conseillerTest = new Conseiller();
        conseillerTest.setId(1L);
        conseillerTest.setNom("Dupont");

        clientTest = new Client();
        clientTest.setId(1L);
        clientTest.setNom("Martin");
        clientTest.setPrenom("Jean");
        clientTest.setEmail("jean.martin@email.com");
        clientTest.setConseiller(conseillerTest);
    }

    @Test
    void findById_clientExistant_retourneClientDTO() {
        // GIVEN : le repository retournera notre client de test
        when(clientRepository.findById(1L)).thenReturn(Optional.of(clientTest));

        // WHEN : on appelle la méthode à tester
        ClientDTO result = clientService.findById(1L);

        // THEN : on vérifie le résultat
        assertThat(result).isNotNull();
        assertThat(result.getNom()).isEqualTo("Martin");
        assertThat(result.getPrenom()).isEqualTo("Jean");
        assertThat(result.getConseillerId()).isEqualTo(1L);

        // Vérifie que findById a bien été appelé une fois avec l'argument 1L
        verify(clientRepository, times(1)).findById(1L);
    }

    @Test
    void findById_clientInexistant_leveException() {
        // GIVEN : le repository ne trouve rien
        when(clientRepository.findById(99L)).thenReturn(Optional.empty());

        // THEN : on s'attend à ce qu'une exception soit levée
        assertThatThrownBy(() -> clientService.findById(99L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("99");
    }

    @Test
    void findAll_retourneTousLesClients() {
        when(clientRepository.findAll()).thenReturn(List.of(clientTest));

        List<ClientDTO> result = clientService.findAll();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getNom()).isEqualTo("Martin");
    }

    @Test
    void create_avecConseillerValide_retourneClientCree() {
        // GIVEN
        ClientCreateDTO dto = new ClientCreateDTO();
        dto.setNom("Leroy");
        dto.setPrenom("Alice");
        dto.setEmail("alice@email.com");
        dto.setConseillerId(1L);

        when(conseillerRepository.findById(1L)).thenReturn(Optional.of(conseillerTest));
        when(clientRepository.save(any(Client.class))).thenAnswer(invocation -> {
            Client c = invocation.getArgument(0);
            c.setId(2L); // Simule l'id généré par la base
            return c;
        });

        // WHEN
        ClientDTO result = clientService.create(dto);

        // THEN
        assertThat(result.getNom()).isEqualTo("Leroy");
        assertThat(result.getId()).isEqualTo(2L);
        verify(clientRepository).save(any(Client.class));
    }

    @Test
    void delete_clientInexistant_leveException() {
        when(clientRepository.existsById(99L)).thenReturn(false);

        assertThatThrownBy(() -> clientService.delete(99L))
                .isInstanceOf(ResourceNotFoundException.class);

        // Vérifie que deleteById n'a JAMAIS été appelé (protection)
        verify(clientRepository, never()).deleteById(any());
    }
}
