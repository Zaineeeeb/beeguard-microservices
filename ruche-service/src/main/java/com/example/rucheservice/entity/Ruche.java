package com.example.rucheservice.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "ruche")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Ruche {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String code;

    @Column(nullable = false)
    private String fleur;

    // Seuils de temperature ideale pour proteger la colonie
    @Column(name = "temp_min", nullable = false)
    private Double tempMin;

    @Column(name = "temp_max", nullable = false)
    private Double tempMax;

    // Poids a atteindre pour declencher la recolte du miel
    @Column(name = "poids_cible", nullable = false)
    private Double poidsCible;

    // Une ruche appartient a un rucher (relation ManyToOne)
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "rucher_id", nullable = false)
    private Rucher rucher;
}
