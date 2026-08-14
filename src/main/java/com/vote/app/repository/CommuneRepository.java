// package com.vote.app.repository;

// public class CommuneRepository {

// }
// CommuneRepository.java
package com.vote.app.repository;

import com.vote.app.entity.Commune;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface CommuneRepository extends JpaRepository<Commune, Long> {
    Optional<Commune> findByCode(String code);

    List<Commune> findByProvinceId(Long provinceId);

}