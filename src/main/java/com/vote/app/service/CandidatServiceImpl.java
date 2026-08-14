// package com.vote.app.service;

// public class CandidatServiceImpl {

// }
package com.vote.app.service;

import com.vote.app.dto.request.CandidatRequest;
import com.vote.app.entity.Candidat;
import com.vote.app.entity.Citoyen;
import com.vote.app.entity.PartiPolitique;
import com.vote.app.entity.Province;
import com.vote.app.enums.TypeCandidat;
import com.vote.app.exception.BusinessRuleException;
import com.vote.app.exception.ResourceNotFoundException;
import com.vote.app.repository.CandidatRepository;
import com.vote.app.repository.CitoyenRepository;
import com.vote.app.repository.PartiPolitiqueRepository;
import com.vote.app.repository.ProvinceRepository;
import com.vote.app.repository.VoteRepository;
import com.vote.app.service.CandidatService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CandidatServiceImpl implements CandidatService {

    private final CandidatRepository candidatRepository;
    private final CitoyenRepository citoyenRepository;
    private final PartiPolitiqueRepository partiPolitiqueRepository;
    private final ProvinceRepository provinceRepository;
    private final VoteRepository voteRepository;

    @Override
    public Candidat createCandidat(CandidatRequest request) {
        Citoyen citoyen = citoyenRepository.findById(request.getCitoyenId())
                .orElseThrow(() -> new ResourceNotFoundException("Citoyen not found"));
        PartiPolitique parti = partiPolitiqueRepository.findById(request.getPartiPolitiqueId())
                .orElseThrow(() -> new ResourceNotFoundException("Parti not found"));

        if (request.getType() == TypeCandidat.DEPUTE_PROVINCIAL && request.getProvinceId() == null) {
            throw new BusinessRuleException("Province is required for DEPUTE_PROVINCIAL");
        }
        if (request.getType() == TypeCandidat.PRESIDENT && request.getProvinceId() != null) {
            throw new BusinessRuleException("Province must be null for PRESIDENT");
        }

        Province province = null;
        if (request.getProvinceId() != null) {
            province = provinceRepository.findById(request.getProvinceId())
                    .orElseThrow(() -> new ResourceNotFoundException("Province not found"));
        }

        Candidat candidat = new Candidat();
        candidat.setNumero(request.getNumero());
        candidat.setCitoyen(citoyen);
        candidat.setPartiPolitique(parti);
        candidat.setType(request.getType());
        candidat.setProvince(province);
        candidat.setSlogan(request.getSlogan());
        candidat.setBiographie(request.getBiographie());
        candidat.setPhoto(request.getPhoto());
        return candidatRepository.save(candidat);
    }

    @Override
    public Candidat updateCandidat(Long id, CandidatRequest request) {
        Candidat candidat = getCandidatById(id);
        Citoyen citoyen = citoyenRepository.findById(request.getCitoyenId())
                .orElseThrow(() -> new ResourceNotFoundException("Citoyen not found"));
        PartiPolitique parti = partiPolitiqueRepository.findById(request.getPartiPolitiqueId())
                .orElseThrow(() -> new ResourceNotFoundException("Parti not found"));

        if (request.getType() == TypeCandidat.DEPUTE_PROVINCIAL && request.getProvinceId() == null) {
            throw new BusinessRuleException("Province is required for DEPUTE_PROVINCIAL");
        }
        if (request.getType() == TypeCandidat.PRESIDENT && request.getProvinceId() != null) {
            throw new BusinessRuleException("Province must be null for PRESIDENT");
        }

        Province province = null;
        if (request.getProvinceId() != null) {
            province = provinceRepository.findById(request.getProvinceId())
                    .orElseThrow(() -> new ResourceNotFoundException("Province not found"));
        }

        candidat.setNumero(request.getNumero());
        candidat.setCitoyen(citoyen);
        candidat.setPartiPolitique(parti);
        candidat.setType(request.getType());
        candidat.setProvince(province);
        candidat.setSlogan(request.getSlogan());
        candidat.setBiographie(request.getBiographie());
        candidat.setPhoto(request.getPhoto());
        return candidatRepository.save(candidat);
    }

    @Override
    public void deleteCandidat(Long id) {
        if (!voteRepository.findByCandidatPresidentId(id).isEmpty() ||
                !voteRepository.findByCandidatProvincialId(id).isEmpty()) {
            throw new BusinessRuleException("Cannot delete candidate because they have received votes");
        }
        candidatRepository.deleteById(id);
    }

    @Override
    public List<Candidat> getAllCandidats() {
        return candidatRepository.findAll();
    }

    @Override
    public Candidat getCandidatById(Long id) {
        return candidatRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Candidat not found"));
    }

    @Override
    public List<Candidat> getCandidatsByTypeAndProvince(TypeCandidat type, Long provinceId) {
        if (type == TypeCandidat.PRESIDENT) {
            return candidatRepository.findByType(type);
        } else {
            return candidatRepository.findByTypeAndProvinceId(type, provinceId);
        }
    }
}