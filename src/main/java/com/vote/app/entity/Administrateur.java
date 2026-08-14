package com.vote.app.entity;

import com.vote.app.enums.RoleAdmin;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
public class Administrateur {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String password; // will be encoded

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RoleAdmin role;
}