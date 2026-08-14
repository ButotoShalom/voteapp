// package com.vote.app.service;

// public class ElectionService {

// }
package com.vote.app.service;

import com.vote.app.dto.request.ElectionRequest;
import com.vote.app.dto.request.ElectionStatusRequest;
import com.vote.app.dto.response.ElectionResultDto;
import com.vote.app.entity.Election;
import com.vote.app.enums.StatutElection;

import java.util.List;

public interface ElectionService {
    Election createElection(ElectionRequest request);

    Election updateElection(Long id, ElectionRequest request);

    void deleteElection(Long id);

    List<Election> getAllElections();

    Election getElectionById(Long id);

    Election updateElectionStatus(Long id, StatutElection newStatus);

    ElectionResultDto getElectionResults(Long electionId);
}