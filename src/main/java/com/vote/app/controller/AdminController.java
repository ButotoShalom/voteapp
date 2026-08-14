// // package com.vote.app.controller;

// // public class AdminController {

// // }
// package com.vote.app.controller;

// import com.vote.app.dto.response.ElectionResultDto;
// import com.vote.app.service.AdminService;
// import lombok.RequiredArgsConstructor;
// import org.springframework.http.ResponseEntity;
// import org.springframework.security.access.prepost.PreAuthorize;
// import org.springframework.web.bind.annotation.*;

// @RestController
// @RequestMapping("/admin")
// @PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN')")
// @RequiredArgsConstructor
// public class AdminController {
//     private final AdminService adminService;

//     @GetMapping("/results/{electionId}")
//     public ResponseEntity<ElectionResultDto> getResults(@PathVariable Long electionId) {
//         return ResponseEntity.ok(adminService.getElectionResults(electionId));
//     }

//     // Additional CRUD endpoints for provinces, communes, citizens, parties,
//     // candidates, elections would be added here.
// }
package com.vote.app.controller;

import com.vote.app.dto.request.*;
import com.vote.app.dto.response.ElectionResultDto;
import com.vote.app.entity.*;
import com.vote.app.enums.StatutElection;
import com.vote.app.enums.TypeCandidat;
import com.vote.app.service.AdminService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasAnyRole('ADMIN', 'SUPER_ADMIN')")
@RequiredArgsConstructor
public class AdminController {

    private final AdminService adminService;

    // ==================== Province ====================
    @PostMapping("/provinces")
    public ResponseEntity<Province> createProvince(@Valid @RequestBody ProvinceRequest request) {
        return ResponseEntity.ok(adminService.createProvince(request));
    }

    @PutMapping("/provinces/{id}")
    public ResponseEntity<Province> updateProvince(@PathVariable Long id, @Valid @RequestBody ProvinceRequest request) {
        return ResponseEntity.ok(adminService.updateProvince(id, request));
    }

    @DeleteMapping("/provinces/{id}")
    public ResponseEntity<Void> deleteProvince(@PathVariable Long id) {
        adminService.deleteProvince(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/provinces")
    public ResponseEntity<List<Province>> getAllProvinces() {
        return ResponseEntity.ok(adminService.getAllProvinces());
    }

    @GetMapping("/provinces/{id}")
    public ResponseEntity<Province> getProvinceById(@PathVariable Long id) {
        return ResponseEntity.ok(adminService.getProvinceById(id));
    }

    // ==================== Commune ====================
    @PostMapping("/communes")
    public ResponseEntity<Commune> createCommune(@Valid @RequestBody CommuneRequest request) {
        return ResponseEntity.ok(adminService.createCommune(request));
    }

    @PutMapping("/communes/{id}")
    public ResponseEntity<Commune> updateCommune(@PathVariable Long id, @Valid @RequestBody CommuneRequest request) {
        return ResponseEntity.ok(adminService.updateCommune(id, request));
    }

    @DeleteMapping("/communes/{id}")
    public ResponseEntity<Void> deleteCommune(@PathVariable Long id) {
        adminService.deleteCommune(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/communes")
    public ResponseEntity<List<Commune>> getAllCommunes() {
        return ResponseEntity.ok(adminService.getAllCommunes());
    }

    @GetMapping("/communes/{id}")
    public ResponseEntity<Commune> getCommuneById(@PathVariable Long id) {
        return ResponseEntity.ok(adminService.getCommuneById(id));
    }

    @GetMapping("/communes/by-province/{provinceId}")
    public ResponseEntity<List<Commune>> getCommunesByProvince(@PathVariable Long provinceId) {
        return ResponseEntity.ok(adminService.getCommunesByProvince(provinceId));
    }

    // ==================== Citoyen ====================
    @PostMapping("/citoyens")
    public ResponseEntity<Citoyen> createCitoyen(@Valid @RequestBody CitoyenRequest request) {
        return ResponseEntity.ok(adminService.createCitoyen(request));
    }

    @PutMapping("/citoyens/{id}")
    public ResponseEntity<Citoyen> updateCitoyen(@PathVariable Long id, @Valid @RequestBody CitoyenRequest request) {
        return ResponseEntity.ok(adminService.updateCitoyen(id, request));
    }

    @DeleteMapping("/citoyens/{id}")
    public ResponseEntity<Void> deleteCitoyen(@PathVariable Long id) {
        adminService.deleteCitoyen(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/citoyens")
    public ResponseEntity<List<Citoyen>> getAllCitoyens() {
        return ResponseEntity.ok(adminService.getAllCitoyens());
    }

    @GetMapping("/citoyens/{id}")
    public ResponseEntity<Citoyen> getCitoyenById(@PathVariable Long id) {
        return ResponseEntity.ok(adminService.getCitoyenById(id));
    }

    // ==================== PartiPolitique ====================
    @PostMapping("/partis")
    public ResponseEntity<PartiPolitique> createParti(@Valid @RequestBody PartiPolitiqueRequest request) {
        return ResponseEntity.ok(adminService.createParti(request));
    }

    @PutMapping("/partis/{id}")
    public ResponseEntity<PartiPolitique> updateParti(@PathVariable Long id,
            @Valid @RequestBody PartiPolitiqueRequest request) {
        return ResponseEntity.ok(adminService.updateParti(id, request));
    }

    @DeleteMapping("/partis/{id}")
    public ResponseEntity<Void> deleteParti(@PathVariable Long id) {
        adminService.deleteParti(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/partis")
    public ResponseEntity<List<PartiPolitique>> getAllPartis() {
        return ResponseEntity.ok(adminService.getAllPartis());
    }

    @GetMapping("/partis/{id}")
    public ResponseEntity<PartiPolitique> getPartiById(@PathVariable Long id) {
        return ResponseEntity.ok(adminService.getPartiById(id));
    }

    // ==================== Candidat ====================
    @PostMapping("/candidats")
    public ResponseEntity<Candidat> createCandidat(@Valid @RequestBody CandidatRequest request) {
        return ResponseEntity.ok(adminService.createCandidat(request));
    }

    @PutMapping("/candidats/{id}")
    public ResponseEntity<Candidat> updateCandidat(@PathVariable Long id, @Valid @RequestBody CandidatRequest request) {
        return ResponseEntity.ok(adminService.updateCandidat(id, request));
    }

    @DeleteMapping("/candidats/{id}")
    public ResponseEntity<Void> deleteCandidat(@PathVariable Long id) {
        adminService.deleteCandidat(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/candidats")
    public ResponseEntity<List<Candidat>> getAllCandidats() {
        return ResponseEntity.ok(adminService.getAllCandidats());
    }

    @GetMapping("/candidats/{id}")
    public ResponseEntity<Candidat> getCandidatById(@PathVariable Long id) {
        return ResponseEntity.ok(adminService.getCandidatById(id));
    }

    // Additional filter – for example, get candidates by type and province
    @GetMapping("/candidats/filter")
    public ResponseEntity<List<Candidat>> getCandidatsByTypeAndProvince(
            @RequestParam TypeCandidat type,
            @RequestParam(required = false) Long provinceId) {
        return ResponseEntity.ok(adminService.getCandidatsByTypeAndProvince(type, provinceId));
    }

    // ==================== Election ====================
    @PostMapping("/elections")
    public ResponseEntity<Election> createElection(@Valid @RequestBody ElectionRequest request) {
        return ResponseEntity.ok(adminService.createElection(request));
    }

    @PutMapping("/elections/{id}")
    public ResponseEntity<Election> updateElection(@PathVariable Long id, @Valid @RequestBody ElectionRequest request) {
        return ResponseEntity.ok(adminService.updateElection(id, request));
    }

    @PatchMapping("/elections/{id}/status")
    public ResponseEntity<Election> updateElectionStatus(@PathVariable Long id,
            @Valid @RequestBody ElectionStatusRequest request) {
        return ResponseEntity.ok(adminService.updateElectionStatus(id, request.getStatut()));
    }

    @DeleteMapping("/elections/{id}")
    public ResponseEntity<Void> deleteElection(@PathVariable Long id) {
        adminService.deleteElection(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/elections")
    public ResponseEntity<List<Election>> getAllElections() {
        return ResponseEntity.ok(adminService.getAllElections());
    }

    @GetMapping("/elections/{id}")
    public ResponseEntity<Election> getElectionById(@PathVariable Long id) {
        return ResponseEntity.ok(adminService.getElectionById(id));
    }

    // ==================== Results ====================
    @GetMapping("/results/{electionId}")
    public ResponseEntity<ElectionResultDto> getResults(@PathVariable Long electionId) {
        return ResponseEntity.ok(adminService.getElectionResults(electionId));
    }
}