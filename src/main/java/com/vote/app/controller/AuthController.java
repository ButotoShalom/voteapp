// package com.vote.app.controller;

// public class AuthController {

// }
package com.vote.app.controller;

import com.vote.app.dto.request.AdminLoginRequest;
import com.vote.app.dto.request.CitizenLoginRequest;
import com.vote.app.dto.response.JwtResponse;
import com.vote.app.entity.Administrateur;
import com.vote.app.entity.Citoyen;
import com.vote.app.exception.BusinessRuleException;
import com.vote.app.repository.AdministrateurRepository;
import com.vote.app.repository.CitoyenRepository;
import com.vote.app.config.JwtUtil;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final CitoyenRepository citoyenRepository;
    private final AdministrateurRepository administrateurRepository;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/login/citizen")
    public ResponseEntity<JwtResponse> loginCitizen(@Valid @RequestBody CitizenLoginRequest request) {
        Citoyen citoyen = citoyenRepository.findByNumeroCarteAndNom(request.getNumeroCarte(), request.getNom())
                .orElseThrow(() -> new BusinessRuleException("Invalid credentials"));
        String token = jwtUtil.generateToken(citoyen.getNumeroCarte(), "CITIZEN");
        return ResponseEntity.ok(new JwtResponse(token, citoyen.getId(), "CITIZEN"));
    }

    @PostMapping("/login/admin")
    public ResponseEntity<JwtResponse> loginAdmin(@Valid @RequestBody AdminLoginRequest request) {
        Administrateur admin = administrateurRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new BusinessRuleException("Invalid credentials"));
        if (!passwordEncoder.matches(request.getPassword(), admin.getPassword())) {
            throw new BusinessRuleException("Invalid credentials");
        }
        String token = jwtUtil.generateToken(admin.getUsername(), admin.getRole().name());
        return ResponseEntity.ok(new JwtResponse(token, admin.getId(), admin.getRole().name()));
    }
}