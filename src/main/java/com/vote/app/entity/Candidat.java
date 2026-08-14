package com.vote.app.entity;

import com.vote.app.enums.TypeCandidat;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
public class Candidat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String numero;

    @OneToOne
    @JoinColumn(name = "citoyen_id", nullable = false)
    private Citoyen citoyen;

    @ManyToOne
    @JoinColumn(name = "parti_politique_id", nullable = false)
    private PartiPolitique partiPolitique;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TypeCandidat type;

    @ManyToOne
    @JoinColumn(name = "province_id")
    private Province province; // null for PRESIDENT

    private String slogan;
    private String biographie;
    private String photo;
}