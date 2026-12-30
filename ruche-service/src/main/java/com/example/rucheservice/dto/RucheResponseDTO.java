package com.example.rucheservice.dto;

import lombok.Builder;
import lombok.Data;

// DTO renvoye au client et au controle-service (inclut l'email du rucher sans exposer l'entite JPA)
@Data
@Builder
public class RucheResponseDTO {
    private Long id;
    private String code;
    private String fleur;
    private Double tempMin;
    private Double tempMax;
    private Double poidsCible;
    private Long rucherId;
    private String nomRucher;
    private String region;
    private String emailApiculteur;
}
