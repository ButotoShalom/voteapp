// package com.vote.app.repository;

// public @interface ElectionRepository {

// }
// ElectionRepository.java
package com.vote.app.repository;

import com.vote.app.entity.Election;
import com.vote.app.enums.StatutElection;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ElectionRepository extends JpaRepository<Election, Long> {
    Optional<Election> findByStatut(StatutElection statut);
}