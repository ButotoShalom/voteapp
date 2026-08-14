// package com.vote.app.config;

// public class CustomUserDetailsService {

// }
package com.vote.app.config;

import com.vote.app.entity.Administrateur;
import com.vote.app.entity.Citoyen;
import com.vote.app.repository.AdministrateurRepository;
import com.vote.app.repository.CitoyenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
    private final CitoyenRepository citoyenRepository;
    private final AdministrateurRepository administrateurRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Try citoyen
        Citoyen citoyen = citoyenRepository.findByNumeroCarte(username).orElse(null);
        if (citoyen != null) {
            return new User(citoyen.getNumeroCarte(), "",
                    Collections.singletonList(new SimpleGrantedAuthority("ROLE_CITIZEN")));
        }
        // Try admin
        Administrateur admin = administrateurRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
        return new User(admin.getUsername(), admin.getPassword(),
                Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + admin.getRole().name())));
    }
}