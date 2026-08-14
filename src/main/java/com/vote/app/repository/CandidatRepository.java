// package com.vote.app.repository;

// public class CandidatRepository {

// }
// CandidatRepository.java
package com.vote.app.repository;

import com.vote.app.entity.Candidat;
import com.vote.app.enums.TypeCandidat;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CandidatRepository extends JpaRepository<Candidat, Long> {
    List<Candidat> findByTypeAndProvinceId(TypeCandidat type, Long provinceId);

    List<Candidat> findByType(TypeCandidat type);

    List<Candidat> findByCitoyenId(Long citoyenId);

    List<Candidat> findByPartiPolitiqueId(Long partiId);
}