package com.beeguard.alerteservice.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class AlerteResponseDTO {
    private Long id;
    private Long rucheId;
    private String codeRuche;
    private String typeAlerte;
    private String message;
    private String emailDestinataire;
    private boolean resolu;
    private LocalDateTime dateCreation;
}