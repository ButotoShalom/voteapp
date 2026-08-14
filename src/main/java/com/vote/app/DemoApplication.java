package com.vote.app;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean; // ← add this import
import org.springframework.security.crypto.password.PasswordEncoder;

import com.vote.app.entity.Administrateur;
import com.vote.app.enums.RoleAdmin;
import com.vote.app.repository.AdministrateurRepository;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	@Bean
	public CommandLineRunner init(AdministrateurRepository adminRepo, PasswordEncoder encoder) {
		return args -> {
			if (!adminRepo.findByUsername("admin").isPresent()) {
				Administrateur admin = new Administrateur();
				admin.setUsername("admin");
				admin.setPassword(encoder.encode("admin123"));
				admin.setRole(RoleAdmin.SUPER_ADMIN);
				adminRepo.save(admin);
			}
		};
	}
}