package com.beeguard.controleservice.dto;

import lombok.Data;

@Data
public class RucheDTO {
    private Long id;
    private String code;
    private String fleur;
    private Double tempMin;
    private Double tempMax;
    private Double poidsCible;
    private String nomRucher;
    private String emailApiculteur;
}