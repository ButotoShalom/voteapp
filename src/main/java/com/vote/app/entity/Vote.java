package com.vote.app.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@Table(uniqueConstraints = {
        @UniqueConstraint(columnNames = { "election_id", "citoyen_id" }) // one vote per election per citizen
})
public class Vote {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "election_id", nullable = false)
    private Election election;

    @ManyToOne
    @JoinColumn(name = "citoyen_id", nullable = false)
    private Citoyen citoyen;

    // Provincial candidate choice
    @ManyToOne
    @JoinColumn(name = "candidat_provincial_id", nullable = false)
    private Candidat candidatProvincial;

    // Presidential candidate choice
    @ManyToOne
    @JoinColumn(name = "candidat_president_id", nullable = false)
    private Candidat candidatPresident;

    private LocalDateTime dateVote;
}