// package com.vote.app.service;

// public class CitoyenManagementServiceImpl {

// }
package com.vote.app.service;

import com.vote.app.dto.request.CitoyenRequest;
import com.vote.app.entity.Citoyen;
import com.vote.app.entity.Commune;
import com.vote.app.entity.Province;
import com.vote.app.exception.BusinessRuleException;
import com.vote.app.exception.ResourceNotFoundException;
import com.vote.app.repository.CandidatRepository;
import com.vote.app.repository.CitoyenRepository;
import com.vote.app.repository.CommuneRepository;
import com.vote.app.repository.ProvinceRepository;
import com.vote.app.repository.VoteRepository;
import com.vote.app.service.CitoyenManagementService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CitoyenManagementServiceImpl implements CitoyenManagementService {

    private final CitoyenRepository citoyenRepository;
    private final ProvinceRepository provinceRepository;
    private final CommuneRepository communeRepository;
    private final CandidatRepository candidatRepository;
    private final VoteRepository voteRepository;

    @Override
    public Citoyen createCitoyen(CitoyenRequest request) {
        Province province = provinceRepository.findById(request.getProvinceId())
                .orElseThrow(() -> new ResourceNotFoundException("Province not found"));
        Commune commune = communeRepository.findById(request.getCommuneId())
                .orElseThrow(() -> new ResourceNotFoundException("Commune not found"));
        Citoyen citoyen = new Citoyen();
        citoyen.setNumeroCarte(request.getNumeroCarte());
        citoyen.setNom(request.getNom());
        citoyen.setPrenom(request.getPrenom());
        citoyen.setSexe(request.getSexe());
        citoyen.setDateNaissance(request.getDateNaissance());
        citoyen.setPhoto(request.getPhoto());
        citoyen.setProvince(province);
        citoyen.setCommune(commune);
        return citoyenRepository.save(citoyen);
    }

    @Override
    public Citoyen updateCitoyen(Long id, CitoyenRequest request) {
        Citoyen citoyen = getCitoyenById(id);
        Province province = provinceRepository.findById(request.getProvinceId())
                .orElseThrow(() -> new ResourceNotFoundException("Province not found"));
        Commune commune = communeRepository.findById(request.getCommuneId())
                .orElseThrow(() -> new ResourceNotFoundException("Commune not found"));
        citoyen.setNumeroCarte(request.getNumeroCarte());
        citoyen.setNom(request.getNom());
        citoyen.setPrenom(request.getPrenom());
        citoyen.setSexe(request.getSexe());
        citoyen.setDateNaissance(request.getDateNaissance());
        citoyen.setPhoto(request.getPhoto());
        citoyen.setProvince(province);
        citoyen.setCommune(commune);
        return citoyenRepository.save(citoyen);
    }

    @Override
    public void deleteCitoyen(Long id) {
        if (!candidatRepository.findByCitoyenId(id).isEmpty()) {
            throw new BusinessRuleException("Cannot delete citizen because they are a candidate");
        }
        if (!voteRepository.findByCitoyenId(id).isEmpty()) {
            throw new BusinessRuleException("Cannot delete citizen because they have voted");
        }
        citoyenRepository.deleteById(id);
    }

    @Override
    public List<Citoyen> getAllCitoyens() {
        return citoyenRepository.findAll();
    }

    @Override
    public Citoyen getCitoyenById(Long id) {
        return citoyenRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Citoyen not found"));
    }
}