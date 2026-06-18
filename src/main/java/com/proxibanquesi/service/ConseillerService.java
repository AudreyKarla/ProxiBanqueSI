package com.proxibanquesi.service;

import com.proxibanquesi.entity.Conseiller;
import com.proxibanquesi.exception.ResourceNotFoundException;
import com.proxibanquesi.repository.ConseillerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ConseillerService {

    private final ConseillerRepository conseillerRepository;

    public List<Conseiller> findAll() {
        return conseillerRepository.findAll();
    }

    public Conseiller findById(Long id) {
        return conseillerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Conseiller non trouvé : " + id));
    }

    public List<Conseiller> findByAgence(Long agenceId) {
        return conseillerRepository.findByAgenceId(agenceId);
    }

    public Conseiller save(Conseiller conseiller) {
        return conseillerRepository.save(conseiller);
    }

    public void delete(Long id) {
        if (!conseillerRepository.existsById(id)) {
            throw new ResourceNotFoundException("Conseiller non trouvé : " + id);
        }
        conseillerRepository.deleteById(id);
    }
}
