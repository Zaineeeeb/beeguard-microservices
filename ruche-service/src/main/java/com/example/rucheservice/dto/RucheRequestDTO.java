package com.example.rucheservice.dto;

import lombok.Data;

// DTO utilise pour recevoir les donnees de creation d'une ruche depuis l'API
@Data
public class RucheRequestDTO {
    private String code;
    private String fleur;
    private Double tempMin;
    private Double tempMax;
    private Double poidsCible;
    private Long rucherId;
}
