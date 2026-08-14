// package com.vote.app.service;

// public class PartiPolitiqueServiceImpl {

// }
package com.vote.app.service;

import com.vote.app.dto.request.PartiPolitiqueRequest;
import com.vote.app.entity.PartiPolitique;
import com.vote.app.exception.BusinessRuleException;
import com.vote.app.exception.ResourceNotFoundException;
import com.vote.app.repository.CandidatRepository;
import com.vote.app.repository.PartiPolitiqueRepository;
import com.vote.app.service.PartiPolitiqueService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class PartiPolitiqueServiceImpl implements PartiPolitiqueService {

    private final PartiPolitiqueRepository partiPolitiqueRepository;
    private final CandidatRepository candidatRepository;

    @Override
    public PartiPolitique createParti(PartiPolitiqueRequest request) {
        PartiPolitique parti = new PartiPolitique();
        parti.setNom(request.getNom());
        parti.setSigle(request.getSigle());
        parti.setLogo(request.getLogo());
        return partiPolitiqueRepository.save(parti);
    }

    @Override
    public PartiPolitique updateParti(Long id, PartiPolitiqueRequest request) {
        PartiPolitique parti = getPartiById(id);
        parti.setNom(request.getNom());
        parti.setSigle(request.getSigle());
        parti.setLogo(request.getLogo());
        return partiPolitiqueRepository.save(parti);
    }

    @Override
    public void deleteParti(Long id) {
        if (!candidatRepository.findByPartiPolitiqueId(id).isEmpty()) {
            throw new BusinessRuleException("Cannot delete party because it has candidates");
        }
        partiPolitiqueRepository.deleteById(id);
    }

    @Override
    public List<PartiPolitique> getAllPartis() {
        return partiPolitiqueRepository.findAll();
    }

    @Override
    public PartiPolitique getPartiById(Long id) {
        return partiPolitiqueRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Parti not found"));
    }
}