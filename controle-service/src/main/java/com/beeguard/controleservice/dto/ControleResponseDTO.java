package com.beeguard.controleservice.dto;

import com.beeguard.controleservice.entity.StatutControle;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

// Reponse enrichie renvoyee au client (inclut le code de la ruche recupere en synchrone)
@Data
@Builder
public class ControleResponseDTO {
    private Long id;
    private Long rucheId;
    private String codeRuche;
    private Double temperature;
    private Double poids;
    private boolean parasite;
    private StatutControle statut;
    private Integer scoreSante;
    private String recommandation;
    private LocalDateTime dateControle;
}
