package com.beeguard.controleservice.mapper;

import com.beeguard.controleservice.dto.ControleResponseDTO;
import com.beeguard.controleservice.entity.Controle;
import org.springframework.stereotype.Component;

@Component
public class ControleMapper {

    public ControleResponseDTO versDto(Controle controle, String codeRuche) {
        return ControleResponseDTO.builder()
                .id(controle.getId())
                .rucheId(controle.getRucheId())
                .codeRuche(codeRuche)
                .temperature(controle.getTemperature())
                .poids(controle.getPoids())
                .parasite(controle.isParasite())
                .statut(controle.getStatut())
                .scoreSante(controle.getScoreSante())
                .recommandation(controle.getRecommandation())
                .dateControle(controle.getDateControle())
                .build();
    }
}