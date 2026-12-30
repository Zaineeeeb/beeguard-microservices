package com.beeguard.alerteservice.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "alerte")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Alerte {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ruche_id", nullable = false)
    private Long rucheId;

    @Column(name = "code_ruche", nullable = false)
    private String codeRuche;

    @Column(name = "type_alerte", nullable = false)
    private String typeAlerte;

    @Column(nullable = false, length = 500)
    private String message;

    @Column(name = "email_destinataire", nullable = false)
    private String emailDestinataire;

    // Permet a l'apiculteur de marquer une alerte comme traitee
    @Column(nullable = false)
    private boolean resolu;

    @Column(name = "date_creation", nullable = false)
    private LocalDateTime dateCreation;
}