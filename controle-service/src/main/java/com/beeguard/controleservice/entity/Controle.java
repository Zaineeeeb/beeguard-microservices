package com.beeguard.controleservice.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "controle")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Controle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Reference logique vers l'id de la ruche dans ruche-service
    @Column(name = "ruche_id", nullable = false)
    private Long rucheId;

    @Column(nullable = false)
    private Double temperature;

    @Column(nullable = false)
    private Double poids;

    @Column(nullable = false)
    private boolean parasite;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatutControle statut;

    // Note de sante sur 100 calculee automatiquement selon les seuils
    @Column(name = "score_sante", nullable = false)
    private Integer scoreSante;

    @Column(nullable = false, length = 500)
    private String recommandation;

    @Column(name = "date_controle", nullable = false)
    private LocalDateTime dateControle;
}