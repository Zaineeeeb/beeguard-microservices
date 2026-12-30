package com.beeguard.alerteservice.controller;

import com.beeguard.alerteservice.dto.AlerteResponseDTO;
import com.beeguard.alerteservice.service.AlerteService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/alertes")
@RequiredArgsConstructor
public class AlerteController {

    private final AlerteService alerteService;

    @GetMapping
    public List<AlerteResponseDTO> listerToutes() {
        return alerteService.listerToutes();
    }

    @GetMapping("/non-resolues")
    public List<AlerteResponseDTO> listerNonResolues() {
        return alerteService.listerNonResolues();
    }

    @PutMapping("/{id}/resoudre")
    public AlerteResponseDTO marquerCommeResolue(@PathVariable Long id) {
        return alerteService.marquerCommeResolue(id);
    }
}