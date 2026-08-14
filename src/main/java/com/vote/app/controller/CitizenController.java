// package com.vote.app.controller;

// public class CitizenController {

// }
package com.vote.app.controller;

import com.vote.app.dto.request.VoteRequest;
import com.vote.app.dto.response.CandidatDto;
import com.vote.app.entity.Citoyen;
import com.vote.app.exception.ResourceNotFoundException;
import com.vote.app.repository.CitoyenRepository;
import com.vote.app.service.CitizenService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/citizen")
@RequiredArgsConstructor
public class CitizenController {
    private final CitizenService citizenService;
    private final CitoyenRepository citoyenRepository;

    @GetMapping("/candidates/provincial")
    public List<CandidatDto> getProvincialCandidates(Authentication authentication) {
        String cardNumber = authentication.getName();
        Citoyen citoyen = citoyenRepository.findByNumeroCarte(cardNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Citizen not found"));
        return citizenService.getProvincialCandidates(citoyen.getId());
    }

    @GetMapping("/candidates/presidential")
    public List<CandidatDto> getPresidentialCandidates() {
        return citizenService.getPresidentialCandidates();
    }

    @PostMapping("/vote")
    public ResponseEntity<Void> vote(@Valid @RequestBody VoteRequest voteRequest, Authentication authentication) {
        String cardNumber = authentication.getName();
        Citoyen citoyen = citoyenRepository.findByNumeroCarte(cardNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Citizen not found"));
        citizenService.castVote(citoyen.getId(), voteRequest);
        return ResponseEntity.ok().build();
    }
}