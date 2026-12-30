package com.beeguard.controleservice.repository;

import com.beeguard.controleservice.entity.Controle;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ControleRepository extends JpaRepository<Controle, Long> {
    List<Controle> findByRucheId(Long rucheId);
}