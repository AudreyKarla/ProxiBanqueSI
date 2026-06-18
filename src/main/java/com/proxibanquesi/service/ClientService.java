package com.proxibanquesi.service;

import com.proxibanquesi.dto.ClientCreateDTO;
import com.proxibanquesi.dto.ClientDTO;
import com.proxibanquesi.entity.Client;
import com.proxibanquesi.entity.Conseiller;
import com.proxibanquesi.exception.ResourceNotFoundException;
import com.proxibanquesi.repository.ClientRepository;
import com.proxibanquesi.repository.ConseillerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

// @Service indique à Spring que cette classe contient la logique métier
// Elle sera instanciée automatiquement et injectable dans d'autres classes (@Autowired ou constructeur)
@Service
// @RequiredArgsConstructor (Lombok) génère un constructeur avec tous les champs final
// C'est la meilleure façon d'injecter les dépendances (plutôt que @Autowired sur le champ)
@RequiredArgsConstructor
public class ClientService {

    private final ClientRepository clientRepository;
    private final ConseillerRepository conseillerRepository;

    public List<ClientDTO> findAll() {
        return clientRepository.findAll()
                .stream()
                .map(this::toDTO) // Pour chaque client, convertir en DTO
                .collect(Collectors.toList());
    }

    public ClientDTO findById(Long id) {
        Client client = clientRepository.findById(id)
                // Si non trouvé, on lance une exception : le GlobalExceptionHandler la transformera en 404
                .orElseThrow(() -> new ResourceNotFoundException("Client non trouvé : " + id));
        return toDTO(client);
    }

    public List<ClientDTO> findByConseiller(Long conseillerId) {
        return clientRepository.findByConseillerId(conseillerId)
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public ClientDTO create(ClientCreateDTO dto) {
        Conseiller conseiller = conseillerRepository.findById(dto.getConseillerId())
                .orElseThrow(() -> new ResourceNotFoundException("Conseiller non trouvé : " + dto.getConseillerId()));

        Client client = new Client();
        client.setNom(dto.getNom());
        client.setPrenom(dto.getPrenom());
        client.setTelephone(dto.getTelephone());
        client.setEmail(dto.getEmail());
        client.setAdresse(dto.getAdresse());
        client.setConseiller(conseiller);

        // save() insère en base si l'id est null, sinon met à jour
        return toDTO(clientRepository.save(client));
    }

    public ClientDTO update(Long id, ClientCreateDTO dto) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Client non trouvé : " + id));

        client.setNom(dto.getNom());
        client.setPrenom(dto.getPrenom());
        client.setTelephone(dto.getTelephone());
        client.setEmail(dto.getEmail());
        client.setAdresse(dto.getAdresse());

        return toDTO(clientRepository.save(client));
    }

    public void delete(Long id) {
        if (!clientRepository.existsById(id)) {
            throw new ResourceNotFoundException("Client non trouvé : " + id);
        }
        clientRepository.deleteById(id);
    }

    // Méthode privée de conversion Entité → DTO
    // On centralise la conversion ici pour ne pas la dupliquer
    private ClientDTO toDTO(Client client) {
        ClientDTO dto = new ClientDTO();
        dto.setId(client.getId());
        dto.setNom(client.getNom());
        dto.setPrenom(client.getPrenom());
        dto.setTelephone(client.getTelephone());
        dto.setEmail(client.getEmail());
        dto.setAdresse(client.getAdresse());
        if (client.getConseiller() != null) {
            dto.setConseillerId(client.getConseiller().getId());
        }
        return dto;
    }
}
