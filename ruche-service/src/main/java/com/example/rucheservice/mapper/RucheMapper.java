package com.example.rucheservice.mapper;

import com.example.rucheservice.dto.RucheRequestDTO;
import com.example.rucheservice.dto.RucheResponseDTO;
import com.example.rucheservice.entity.Ruche;
import com.example.rucheservice.entity.Rucher;
import org.springframework.stereotype.Component;

@Component
public class RucheMapper {

    // Transformation DTO -> Entite pour l'enregistrement en base
    public Ruche versEntite(RucheRequestDTO dto, Rucher rucher) {
        return Ruche.builder()
                .code(dto.getCode())
                .fleur(dto.getFleur())
                .tempMin(dto.getTempMin())
                .tempMax(dto.getTempMax())
                .poidsCible(dto.getPoidsCible())
                .rucher(rucher)
                .build();
    }

    // Transformation Entite -> DTO pour l'affichage JSON
    public RucheResponseDTO versDto(Ruche ruche) {
        return RucheResponseDTO.builder()
                .id(ruche.getId())
                .code(ruche.getCode())
                .fleur(ruche.getFleur())
                .tempMin(ruche.getTempMin())
                .tempMax(ruche.getTempMax())
                .poidsCible(ruche.getPoidsCible())
                .rucherId(ruche.getRucher().getId())
                .nomRucher(ruche.getRucher().getNom())
                .region(ruche.getRucher().getRegion())
                .emailApiculteur(ruche.getRucher().getEmail())
                .build();
    }
}