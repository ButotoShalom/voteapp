// package com.vote.app.repository;

// public class PartiPolitiqueRepository {

// }
// PartiPolitiqueRepository.java
package com.vote.app.repository;

import com.vote.app.entity.PartiPolitique;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PartiPolitiqueRepository extends JpaRepository<PartiPolitique, Long> {
}