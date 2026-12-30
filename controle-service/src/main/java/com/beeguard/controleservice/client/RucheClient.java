package com.beeguard.controleservice.client;

import com.beeguard.controleservice.dto.RucheDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

// Client OpenFeign pour interroger ruche-service de maniere synchrone.
// On met l'url en dur pour les tests directs ; on l'enlevera quand Eureka sera actif.
@FeignClient(name = "ruche-service")
public interface RucheClient {
    @GetMapping("/api/ruches/{id}")
    RucheDTO getRucheById(@PathVariable("id") Long id);
}