// package com.vote.app.controller;

// public class PartiPolitiqueController {

// }
package com.vote.app.controller;

import com.vote.app.dto.request.PartiPolitiqueRequest;
import com.vote.app.entity.PartiPolitique;
import com.vote.app.service.PartiPolitiqueService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/partis")
@PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN')")
@RequiredArgsConstructor
public class PartiPolitiqueController {

    private final PartiPolitiqueService partiService;

    @PostMapping
    public ResponseEntity<PartiPolitique> create(@Valid @RequestBody PartiPolitiqueRequest request) {
        return ResponseEntity.ok(partiService.createParti(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PartiPolitique> update(@PathVariable Long id,
            @Valid @RequestBody PartiPolitiqueRequest request) {
        return ResponseEntity.ok(partiService.updateParti(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        partiService.deleteParti(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<PartiPolitique>> getAll() {
        return ResponseEntity.ok(partiService.getAllPartis());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PartiPolitique> getById(@PathVariable Long id) {
        return ResponseEntity.ok(partiService.getPartiById(id));
    }
}