package com.beeguard.alerteservice.dto;

import lombok.Data;

@Data
public class AlerteEvent {
    private Long rucheId;
    private String codeRuche;
    private String type;
    private String message;
    private String emailDestinataire;
}
