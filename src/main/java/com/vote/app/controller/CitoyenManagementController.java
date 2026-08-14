// package com.vote.app.controller;

// public class CitoyenManagementController {

// }
package com.vote.app.controller;

import com.vote.app.dto.request.CitoyenRequest;
import com.vote.app.entity.Citoyen;
import com.vote.app.service.CitoyenManagementService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/citoyens")
@PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN')")
@RequiredArgsConstructor
public class CitoyenManagementController {

    private final CitoyenManagementService citoyenService;

    @PostMapping
    public ResponseEntity<Citoyen> create(@Valid @RequestBody CitoyenRequest request) {
        return ResponseEntity.ok(citoyenService.createCitoyen(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Citoyen> update(@PathVariable Long id, @Valid @RequestBody CitoyenRequest request) {
        return ResponseEntity.ok(citoyenService.updateCitoyen(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        citoyenService.deleteCitoyen(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<Citoyen>> getAll() {
        return ResponseEntity.ok(citoyenService.getAllCitoyens());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Citoyen> getById(@PathVariable Long id) {
        return ResponseEntity.ok(citoyenService.getCitoyenById(id));
    }
}