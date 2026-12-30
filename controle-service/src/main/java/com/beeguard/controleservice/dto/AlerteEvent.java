package com.beeguard.controleservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AlerteEvent {
    private Long rucheId;
    private String codeRuche;
    private String type;
    private String message;
    private String emailDestinataire;
}