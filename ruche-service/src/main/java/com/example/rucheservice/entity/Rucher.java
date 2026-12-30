package com.example.rucheservice.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "rucher")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Rucher {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nom;

    @Column(nullable = false)
    private String region;

    // Email de l'apiculteur responsable de ce rucher
    @Column(nullable = false)
    private String email;
}
