// package com.vote.app.controller;

// public class CommuneController {

// }
package com.vote.app.controller;

import com.vote.app.dto.request.CommuneRequest;
import com.vote.app.entity.Commune;
import com.vote.app.service.CommuneService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/communes")
@PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN')")
@RequiredArgsConstructor
public class CommuneController {

    private final CommuneService communeService;

    @PostMapping
    public ResponseEntity<Commune> create(@Valid @RequestBody CommuneRequest request) {
        return ResponseEntity.ok(communeService.createCommune(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Commune> update(@PathVariable Long id, @Valid @RequestBody CommuneRequest request) {
        return ResponseEntity.ok(communeService.updateCommune(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        communeService.deleteCommune(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<Commune>> getAll() {
        return ResponseEntity.ok(communeService.getAllCommunes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Commune> getById(@PathVariable Long id) {
        return ResponseEntity.ok(communeService.getCommuneById(id));
    }

    @GetMapping("/by-province/{provinceId}")
    public ResponseEntity<List<Commune>> getByProvince(@PathVariable Long provinceId) {
        return ResponseEntity.ok(communeService.getCommunesByProvince(provinceId));
    }
}