// package com.vote.app.repository;

// public class CitoyenRepository {

// }
// CitoyenRepository.java
package com.vote.app.repository;

import com.vote.app.entity.Citoyen;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CitoyenRepository extends JpaRepository<Citoyen, Long> {
    Optional<Citoyen> findByNumeroCarte(String numeroCarte);

    Optional<Citoyen> findByNumeroCarteAndNom(String numeroCarte, String nom);
}