// package com.vote.app.service;

// public class ElectionServiceImpl {

// }
package com.vote.app.service;

import com.vote.app.dto.request.ElectionRequest;
import com.vote.app.dto.response.CandidatResultDto;
import com.vote.app.dto.response.ElectionResultDto;
import com.vote.app.entity.Candidat;
import com.vote.app.entity.Election;
import com.vote.app.entity.Vote;
import com.vote.app.enums.StatutElection;
import com.vote.app.exception.BusinessRuleException;
import com.vote.app.exception.ResourceNotFoundException;
import com.vote.app.mapper.CandidatMapper;
import com.vote.app.repository.CandidatRepository;
import com.vote.app.repository.ElectionRepository;
import com.vote.app.repository.VoteRepository;
import com.vote.app.service.ElectionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ElectionServiceImpl implements ElectionService {

    private final ElectionRepository electionRepository;
    private final VoteRepository voteRepository;
    private final CandidatRepository candidatRepository;
    private final CandidatMapper candidatMapper;

    @Override
    public Election createElection(ElectionRequest request) {
        Election election = new Election();
        election.setTitre(request.getTitre());
        election.setType(request.getType());
        election.setDateDebut(request.getDateDebut());
        election.setDateFin(request.getDateFin());
        election.setStatut(StatutElection.OUVERTE);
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