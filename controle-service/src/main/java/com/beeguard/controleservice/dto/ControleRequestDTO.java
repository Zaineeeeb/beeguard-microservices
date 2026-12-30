package com.beeguard.controleservice.dto;

import lombok.Data;

// Donnees envoyees lors d'un nouveau releve sur une ruche
@Data
public class ControleRequestDTO {
    private Long rucheId;
    private Double temperature;
    private Double poids;
    private boolean parasite;
}