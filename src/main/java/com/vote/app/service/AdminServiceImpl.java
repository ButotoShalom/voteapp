// package com.vote.app.service; // ← corrected package

// import com.vote.app.dto.response.CandidatDto; // ← added
// import com.vote.app.dto.response.CandidatResultDto; // ← added
// import com.vote.app.dto.response.ElectionResultDto; // ← added
// import com.vote.app.entity.Candidat;
// import com.vote.app.entity.Election;
// import com.vote.app.entity.Vote;
// import com.vote.app.enums.StatutElection;
// import com.vote.app.exception.BusinessRuleException;
// import com.vote.app.exception.ResourceNotFoundException;
// import com.vote.app.mapper.CandidatMapper; // ← added
// import com.vote.app.repository.CandidatRepository;
// import com.vote.app.repository.ElectionRepository;
// import com.vote.app.repository.VoteRepository;
// import com.vote.app.service.AdminService; // ← added
// import lombok.RequiredArgsConstructor;
// import org.springframework.stereotype.Service;
// import org.springframework.transaction.annotation.Transactional;

// import java.util.List;
// import java.util.Map;
// import java.util.stream.Collectors;

// @Service
// @RequiredArgsConstructor
// @Transactional
// public class AdminServiceImpl implements AdminService { // ← implements

//     private final ElectionRepository electionRepository;
//     private final VoteRepository voteRepository;
//     private final CandidatRepository candidatRepository;
//     private final CandidatMapper candidatMapper; // ← now resolved

//     @Override
//     public ElectionResultDto getElectionResults(Long electionId) {
//         Election election = electionRepository.findById(electionId)
//                 .orElseThrow(() -> new ResourceNotFoundException("Election not found"));
//         if (election.getStatut() != StatutElection.FERMEE) {
//             throw new BusinessRuleException("Results are only available after election is closed");
//         }

//         List<Vote> votes = voteRepository.findByElectionId(electionId);

//         // Count presidential votes
//         Map<Long, Long> presidentVotes = votes.stream()
//                 .collect(Collectors.groupingBy(v -> v.getCandidatPresident().getId(), Collectors.counting()));

//         // Count provincial votes
//         Map<Long, Long> provincialVotes = votes.stream()
//                 .collect(Collectors.groupingBy(v -> v.getCandidatProvincial().getId(), Collectors.counting()));

//         ElectionResultDto result = new ElectionResultDto();
//         result.setElectionId(electionId);
//         result.setElectionTitle(election.getTitre());

//         List<CandidatResultDto> presidentResults = presidentVotes.entrySet().stream()
//                 .map(e -> {
//                     Candidat c = candidatRepository.findById(e.getKey()).orElseThrow();
//                     CandidatResultDto dto = new CandidatResultDto();
//                     dto.setCandidat(candidatMapper.toDto(c));
//                     dto.setVoteCount(e.getValue());
//                     return dto;
//                 }).collect(Collectors.toList());

//         List<CandidatResultDto> provincialResults = provincialVotes.entrySet().stream()
//                 .map(e -> {
//                     Candidat c = candidatRepository.findById(e.getKey()).orElseThrow();
//                     CandidatResultDto dto = new CandidatResultDto();
//                     dto.setCandidat(candidatMapper.toDto(c));
//                     dto.setVoteCount(e.getValue());
//                     return dto;
//                 }).collect(Collectors.toList());

//         result.setPresidentResults(presidentResults);
//         result.setProvincialResults(provincialResults);
//         return result;
//     }

//     // Other CRUD methods omitted for brevity...
// }

package com.vote.app.service;

import com.vote.app.dto.request.*;
import com.vote.app.dto.response.CandidatDto;
import com.vote.app.dto.response.CandidatResultDto;
import com.vote.app.dto.response.ElectionResultDto;
import com.vote.app.entity.*;
import com.vote.app.enums.StatutElection;
import com.vote.app.enums.TypeCandidat;
import com.vote.app.exception.BusinessRuleException;
import com.vote.app.exception.ResourceNotFoundException;
import com.vote.app.mapper.CandidatMapper;
import com.vote.app.repository.*;
import com.vote.app.service.AdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class AdminServiceImpl implements AdminService {

    private final ProvinceRepository provinceRepository;
    private final CommuneRepository communeRepository;
    private final CitoyenRepository citoyenRepository;
    private final PartiPolitiqueRepository partiPolitiqueRepository;
    private final CandidatRepository candidatRepository;
    private final ElectionRepository electionRepository;
    private final VoteRepository voteRepository;
    private final CandidatMapper candidatMapper;

    // ==================== Province ====================
    @Override
    public Province createProvince(ProvinceRequest request) {
        Province province = new Province();
        province.setCode(request.getCode());
        province.setLibelle(request.getLibelle());
        province.setPopulation(request.getPopulation());
        return provinceRepository.save(province);
    }

    @Override
    public Province updateProvince(Long id, ProvinceRequest request) {
        Province province = getProvinceById(id);
        province.setCode(request.getCode());
        province.setLibelle(request.getLibelle());
        province.setPopulation(request.getPopulation());
        return provinceRepository.save(province);
    }

    @Override
    public void deleteProvince(Long id) {
        // Check if any commune or citizen references this province; we'll allow if not
        // used.
        if (!communeRepository.findByProvinceId(id).isEmpty()) {
            throw new BusinessRuleException("Cannot delete province because it has communes");
        }
        provinceRepository.deleteById(id);
    }

    @Override
    public List<Province> getAllProvinces() {
        return provinceRepository.findAll();
    }

    @Override
    public Province getProvinceById(Long id) {
        return provinceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Province not found"));
    }

    // ==================== Commune ====================
    @Override
    public Commune createCommune(CommuneRequest request) {
        Province province = getProvinceById(request.getProvinceId());
        Commune commune = new Commune();
        commune.setCode(request.getCode());
        commune.setLibelle(request.getLibelle());
        commune.setPopulation(request.getPopulation());
        commune.setProvince(province);
        return communeRepository.save(commune);
    }

    @Override
    public Commune updateCommune(Long id, CommuneRequest request) {
        Commune commune = getCommuneById(id);
        Province province = getProvinceById(request.getProvinceId());
        commune.setCode(request.getCode());
        commune.setLibelle(request.getLibelle());
        commune.setPopulation(request.getPopulation());
        commune.setProvince(province);
        return communeRepository.save(commune);
    }

    @Override
    public void deleteCommune(Long id) {
        communeRepository.deleteById(id);
    }

    @Override
    public List<Commune> getAllCommunes() {
        return communeRepository.findAll();
    }

    @Override
    public Commune getCommuneById(Long id) {
        return communeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Commune not found"));
    }

    @Override
    public List<Commune> getCommunesByProvince(Long provinceId) {
        return communeRepository.findByProvinceId(provinceId);
    }

    // ==================== Citoyen ====================
    @Override
    public Citoyen createCitoyen(CitoyenRequest request) {
        Province province = getProvinceById(request.getProvinceId());
        Commune commune = getCommuneById(request.getCommuneId());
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
        Province province = getProvinceById(request.getProvinceId());
        Commune commune = getCommuneById(request.getCommuneId());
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
        // Check if citizen is candidate or has votes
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

    // ==================== PartiPolitique ====================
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

    // ==================== Candidat ====================
    @Override
    public Candidat createCandidat(CandidatRequest request) {
        Citoyen citoyen = getCitoyenById(request.getCitoyenId());
        PartiPolitique parti = getPartiById(request.getPartiPolitiqueId());

        // Business rules
        if (request.getType() == TypeCandidat.DEPUTE_PROVINCIAL) {
            if (request.getProvinceId() == null) {
                throw new BusinessRuleException("Province is required for DEPUTE_PROVINCIAL");
            }
        } else { // PRESIDENT
            if (request.getProvinceId() != null) {
                throw new BusinessRuleException("Province must be null for PRESIDENT");
            }
        }

        Candidat candidat = new Candidat();
        candidat.setNumero(request.getNumero());
        candidat.setCitoyen(citoyen);
        candidat.setPartiPolitique(parti);
        candidat.setType(request.getType());
        if (request.getProvinceId() != null) {
            candidat.setProvince(getProvinceById(request.getProvinceId()));
        }
        candidat.setSlogan(request.getSlogan());
        candidat.setBiographie(request.getBiographie());
        candidat.setPhoto(request.getPhoto());
        return candidatRepository.save(candidat);
    }

    @Override
    public Candidat updateCandidat(Long id, CandidatRequest request) {
        Candidat candidat = getCandidatById(id);
        Citoyen citoyen = getCitoyenById(request.getCitoyenId());
        PartiPolitique parti = getPartiById(request.getPartiPolitiqueId());

        if (request.getType() == TypeCandidat.DEPUTE_PROVINCIAL) {
            if (request.getProvinceId() == null) {
                throw new BusinessRuleException("Province is required for DEPUTE_PROVINCIAL");
            }
        } else {
            if (request.getProvinceId() != null) {
                throw new BusinessRuleException("Province must be null for PRESIDENT");
            }
        }

        candidat.setNumero(request.getNumero());
        candidat.setCitoyen(citoyen);
        candidat.setPartiPolitique(parti);
        candidat.setType(request.getType());
        if (request.getProvinceId() != null) {
            candidat.setProvince(getProvinceById(request.getProvinceId()));
        } else {
            candidat.setProvince(null);
        }
        candidat.setSlogan(request.getSlogan());
        candidat.setBiographie(request.getBiographie());
        candidat.setPhoto(request.getPhoto());
        return candidatRepository.save(candidat);
    }

    @Override
    public void deleteCandidat(Long id) {
        // Check if candidate has votes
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

    // ==================== Election ====================
    @Override
    public Election createElection(ElectionRequest request) {
        Election election = new Election();
        election.setTitre(request.getTitre());
        election.setType(request.getType());
        election.setDateDebut(request.getDateDebut());
        election.setDateFin(request.getDateFin());
        election.setStatut(StatutElection.OUVERTE); // default
        return electionRepository.save(election);
    }

    @Override
    public Election updateElection(Long id, ElectionRequest request) {
        Election election = getElectionById(id);
        election.setTitre(request.getTitre());
        election.setType(request.getType());
        election.setDateDebut(request.getDateDebut());
        election.setDateFin(request.getDateFin());
        return electionRepository.save(election);
    }

    @Override
    public void deleteElection(Long id) {
        if (!voteRepository.findByElectionId(id).isEmpty()) {
            throw new BusinessRuleException("Cannot delete election because votes have been cast");
        }
        electionRepository.deleteById(id);
    }

    @Override
    public List<Election> getAllElections() {
        return electionRepository.findAll();
    }

    @Override
    public Election getElectionById(Long id) {
        return electionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Election not found"));
    }

    @Override
    public Election updateElectionStatus(Long id, StatutElection newStatus) {
        Election election = getElectionById(id);
        election.setStatut(newStatus);
        return electionRepository.save(election);
    }

    // ==================== Results ====================
    @Override
    public ElectionResultDto getElectionResults(Long electionId) {
        Election election = getElectionById(electionId);
        if (election.getStatut() != StatutElection.FERMEE) {
            throw new BusinessRuleException("Results are only available after election is closed");
        }

        List<Vote> votes = voteRepository.findByElectionId(electionId);

        Map<Long, Long> presidentVotes = votes.stream()
                .collect(Collectors.groupingBy(v -> v.getCandidatPresident().getId(), Collectors.counting()));

        Map<Long, Long> provincialVotes = votes.stream()
                .collect(Collectors.groupingBy(v -> v.getCandidatProvincial().getId(), Collectors.counting()));

        ElectionResultDto result = new ElectionResultDto();
        result.setElectionId(electionId);
        result.setElectionTitle(election.getTitre());

        List<CandidatResultDto> presidentResults = presidentVotes.entrySet().stream()
                .map(e -> {
                    Candidat c = candidatRepository.findById(e.getKey()).orElseThrow();
                    CandidatResultDto dto = new CandidatResultDto();
                    dto.setCandidat(candidatMapper.toDto(c));
                    dto.setVoteCount(e.getValue());
                    return dto;
                }).collect(Collectors.toList());

        List<CandidatResultDto> provincialResults = provincialVotes.entrySet().stream()
                .map(e -> {
                    Candidat c = candidatRepository.findById(e.getKey()).orElseThrow();
                    CandidatResultDto dto = new CandidatResultDto();
                    dto.setCandidat(candidatMapper.toDto(c));
                    dto.setVoteCount(e.getValue());
                    return dto;
                }).collect(Collectors.toList());

        result.setPresidentResults(presidentResults);
        result.setProvincialResults(provincialResults);
        return result;
    }
}