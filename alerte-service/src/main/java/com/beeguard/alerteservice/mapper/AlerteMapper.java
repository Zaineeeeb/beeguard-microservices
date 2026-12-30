package com.beeguard.alerteservice.mapper;

import com.beeguard.alerteservice.dto.AlerteResponseDTO;
import com.beeguard.alerteservice.entity.Alerte;
import org.springframework.stereotype.Component;

@Component
public class AlerteMapper {

    public AlerteResponseDTO versDto(Alerte alerte) {
        return AlerteResponseDTO.builder()
                .id(alerte.getId())
                .rucheId(alerte.getRucheId())
                .codeRuche(alerte.getCodeRuche())
                .typeAlerte(alerte.getTypeAlerte())
                .message(alerte.getMessage())
                .emailDestinataire(alerte.getEmailDestinataire())
                .resolu(alerte.isResolu())
                .dateCreation(alerte.getDateCreation())
                .build();
    }
}