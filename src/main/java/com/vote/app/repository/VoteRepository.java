// package com.vote.app.repository;

// public class VoteRepository {

// }
// VoteRepository.java
package com.vote.app.repository;

import com.vote.app.entity.Vote;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface VoteRepository extends JpaRepository<Vote, Long> {
    boolean existsByElectionIdAndCitoyenId(Long electionId, Long citoyenId);

    List<Vote> findByElectionId(Long electionId);

    Long countByElectionIdAndCandidatPresidentId(Long electionId, Long candidatId);

    Long countByElectionIdAndCandidatProvincialId(Long electionId, Long candidatId);

    List<Vote> findByCitoyenId(Long citoyenId);

    List<Vote> findByCandidatPresidentId(Long candidatId);

    List<Vote> findByCandidatProvincialId(Long candidatId);
}