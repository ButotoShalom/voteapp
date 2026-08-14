package com.vote.app.service;

// public class CitizenServiceImpl {

// }

// CitizenServiceImpl.java
// package com.vote.app.service.impl;

import com.vote.app.entity.*;
import com.vote.app.enums.StatutElection;
import com.vote.app.enums.TypeCandidat;
import com.vote.app.exception.BusinessRuleException;
import com.vote.app.exception.ResourceNotFoundException;
import com.vote.app.dto.request.VoteRequest;
import com.vote.app.dto.response.CandidatDto;
// import com.vote.app.mapper.CandidatMapper;
import com.vote.app.mapper.CandidatMapper;
import com.vote.app.repository.*;
import com.vote.app.service.CitizenService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class CitizenServiceImpl implements CitizenService {
    private final CitoyenRepository citoyenRepository;
    private final CandidatRepository candidatRepository;
    private final VoteRepository voteRepository;
    private final ElectionRepository electionRepository;
    private final CandidatMapper candidatMapper;

    @Override
    public List<CandidatDto> getProvincialCandidates(Long citizenId) {
        Citoyen citoyen = citoyenRepository.findById(citizenId)
                .orElseThrow(() -> new ResourceNotFoundException("Citizen not found"));
        return candidatRepository.findByTypeAndProvinceId(TypeCandidat.DEPUTE_PROVINCIAL, citoyen.getProvince().getId())
                .stream().map(candidatMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public List<CandidatDto> getPresidentialCandidates() {
        return candidatRepository.findByType(TypeCandidat.PRESIDENT)
                .stream().map(candidatMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public void castVote(Long citizenId, VoteRequest voteRequest) {
        Citoyen citoyen = citoyenRepository.findById(citizenId)
                .orElseThrow(() -> new ResourceNotFoundException("Citizen not found"));

        Election election = electionRepository.findByStatut(StatutElection.OUVERTE)
                .orElseThrow(() -> new BusinessRuleException("No open election"));

        if (voteRepository.existsByElectionIdAndCitoyenId(election.getId(), citizenId)) {
            throw new BusinessRuleException("You have already voted in this election");
        }

        Candidat provincial = candidatRepository.findById(voteRequest.getProvincialCandidatId())
                .orElseThrow(() -> new ResourceNotFoundException("Provincial candidate not found"));
        if (provincial.getType() != TypeCandidat.DEPUTE_PROVINCIAL) {
            throw new BusinessRuleException("Invalid provincial candidate");
        }
        if (!provincial.getProvince().getId().equals(citoyen.getProvince().getId())) {
            throw new BusinessRuleException("Provincial candidate does not belong to your province");
        }

        Candidat president = candidatRepository.findById(voteRequest.getPresidentialCandidatId())
                .orElseThrow(() -> new ResourceNotFoundException("Presidential candidate not found"));
        if (president.getType() != TypeCandidat.PRESIDENT) {
            throw new BusinessRuleException("Invalid presidential candidate");
        }
        if (president.getProvince() != null) {
            throw new BusinessRuleException("Presidential candidate must be national");
        }

        Vote vote = new Vote();
        vote.setElection(election);
        vote.setCitoyen(citoyen);
        vote.setCandidatProvincial(provincial);
        vote.setCandidatPresident(president);
        vote.setDateVote(LocalDateTime.now());
        voteRepository.save(vote);
    }
}