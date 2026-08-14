// package com.vote.app.controller;

// public class CandidatController {

// }
package com.vote.app.controller;

import com.vote.app.dto.request.CandidatRequest;
import com.vote.app.entity.Candidat;
import com.vote.app.enums.TypeCandidat;
import com.vote.app.service.CandidatService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/candidats")
@PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN')")
@RequiredArgsConstructor
public class CandidatController {

    private final CandidatService candidatService;

    @PostMapping
    public ResponseEntity<Candidat> create(@Valid @RequestBody CandidatRequest request) {
        return ResponseEntity.ok(candidatService.createCandidat(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Candidat> update(@PathVariable Long id, @Valid @RequestBody CandidatRequest request) {
        return ResponseEntity.ok(candidatService.updateCandidat(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        candidatService.deleteCandidat(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<Candidat>> getAll() {
        return ResponseEntity.ok(candidatService.getAllCandidats());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Candidat> getById(@PathVariable Long id) {
        return ResponseEntity.ok(candidatService.getCandidatById(id));
    }

    @GetMapping("/filter")
    public ResponseEntity<List<Candidat>> filterByTypeAndProvince(
            @RequestParam TypeCandidat type,
            @RequestParam(required = false) Long provinceId) {
        return ResponseEntity.ok(candidatService.getCandidatsByTypeAndProvince(type, provinceId));
    }
}