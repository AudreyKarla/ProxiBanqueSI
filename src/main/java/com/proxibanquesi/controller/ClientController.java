package com.proxibanquesi.controller;

import com.proxibanquesi.dto.ClientCreateDTO;
import com.proxibanquesi.dto.ClientDTO;
import com.proxibanquesi.service.ClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

// @RestController = @Controller + @ResponseBody
// Chaque méthode renvoie directement du JSON (pas de vue HTML)
@RestController
@RequestMapping("/api/clients") // Préfixe commun à tous les endpoints de ce controller
@RequiredArgsConstructor
public class ClientController {

    private final ClientService clientService;

    // GET /api/clients → liste tous les clients
    @GetMapping
    public List<ClientDTO> findAll() {
        return clientService.findAll();
    }

    // GET /api/clients/5 → récupère le client avec l'id 5
    // @PathVariable extrait la valeur {id} de l'URL
    @GetMapping("/{id}")
    public ClientDTO findById(@PathVariable Long id) {
        return clientService.findById(id);
    }

    // GET /api/clients/conseiller/3 → clients du conseiller 3
    @GetMapping("/conseiller/{conseillerId}")
    public List<ClientDTO> findByConseiller(@PathVariable Long conseillerId) {
        return clientService.findByConseiller(conseillerId);
    }

    // POST /api/clients → crée un client
    // @RequestBody désérialise le JSON du corps de la requête en objet Java
    // ResponseEntity<> permet de contrôler le code HTTP de la réponse
    @PostMapping
    public ResponseEntity<ClientDTO> create(@RequestBody ClientCreateDTO dto) {
        ClientDTO created = clientService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created); // HTTP 201
    }

    // PUT /api/clients/5 → met à jour le client 5
    @PutMapping("/{id}")
    public ClientDTO update(@PathVariable Long id, @RequestBody ClientCreateDTO dto) {
        return clientService.update(id, dto);
    }

    // DELETE /api/clients/5 → supprime le client 5
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        clientService.delete(id);
        return ResponseEntity.noContent().build(); // HTTP 204
    }
}
