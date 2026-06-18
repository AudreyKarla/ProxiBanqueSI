package com.proxibanquesi.service;

import com.proxibanquesi.entity.Agence;
import com.proxibanquesi.exception.ResourceNotFoundException;
import com.proxibanquesi.repository.AgenceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AgenceService {

    private final AgenceRepository agenceRepository;

    public List<Agence> findAll() {
        return agenceRepository.findAll();
    }

    public Agence findById(Long id) {
        return agenceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Agence non trouvée : " + id));
    }

    public Agence save(Agence agence) {
        return agenceRepository.save(agence);
    }

    public void delete(Long id) {
        if (!agenceRepository.existsById(id)) {
            throw new ResourceNotFoundException("Agence non trouvée : " + id);
        }
        agenceRepository.deleteById(id);
    }
}
