package com.beeguard.alerteservice.repository;

import com.beeguard.alerteservice.entity.Alerte;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AlerteRepository extends JpaRepository<Alerte, Long> {
    List<Alerte> findByResoluFalse();
}