// package com.vote.app.repository;

// public class ProvinceRepository {

// }
// ProvinceRepository.java
package com.vote.app.repository;

import com.vote.app.entity.Province;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ProvinceRepository extends JpaRepository<Province, Long> {
    Optional<Province> findByCode(String code);
}