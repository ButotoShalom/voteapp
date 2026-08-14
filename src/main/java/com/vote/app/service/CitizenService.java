// package com.vote.app.service;

// public class CitizenService {

// }
// CitizenService.java
package com.vote.app.service;

import com.vote.app.dto.request.VoteRequest;
import com.vote.app.dto.response.CandidatDto;
import java.util.List;

public interface CitizenService {
    List<CandidatDto> getProvincialCandidates(Long citizenId);

    List<CandidatDto> getPresidentialCandidates();

    void castVote(Long citizenId, VoteRequest voteRequest);
}
