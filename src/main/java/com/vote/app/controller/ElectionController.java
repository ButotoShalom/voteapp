// package com.vote.app.controller;

// public class ElectionController {

// }
package com.vote.app.controller;

import com.vote.app.dto.request.ElectionRequest;
import com.vote.app.dto.request.ElectionStatusRequest;
import com.vote.app.dto.response.ElectionResultDto;
import com.vote.app.entity.Election;
import com.vote.app.service.ElectionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/elections")
@PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN')")
@RequiredArgsConstructor
public class ElectionController {

    private final ElectionService electionService;

    @PostMapping
    public ResponseEntity<Election> create(@Valid @RequestBody ElectionRequest request) {
        return ResponseEntity.ok(electionService.createElection(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Election> update(@PathVariable Long id, @Valid @RequestBody ElectionRequest request) {
        return ResponseEntity.ok(electionService.updateElection(id, request));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Election> updateStatus(@PathVariable Long id,
            @Valid @RequestBody ElectionStatusRequest request) {
        return ResponseEntity.ok(electionService.updateElectionStatus(id, request.getStatut()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        electionService.deleteElection(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<Election>> getAll() {
        return ResponseEntity.ok(electionService.getAllElections());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Election> getById(@PathVariable Long id) {
        return ResponseEntity.ok(electionService.getElectionById(id));
    }

    @GetMapping("/{id}/results")
    public ResponseEntity<ElectionResultDto> getResults(@PathVariable Long id) {
        return ResponseEntity.ok(electionService.getElectionResults(id));
    }
}