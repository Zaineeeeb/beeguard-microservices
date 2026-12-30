package com.beeguard.controleservice.controller;

import com.beeguard.controleservice.dto.ControleRequestDTO;
import com.beeguard.controleservice.dto.ControleResponseDTO;
import com.beeguard.controleservice.service.ControleService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/controles")
@RequiredArgsConstructor
public class ControleController {

    private final ControleService controleService;

    @PostMapping
    public ControleResponseDTO enregistrerControle(@RequestBody ControleRequestDTO dto) {
        return controleService.enregistrerControle(dto);
    }

    @GetMapping
    public List<ControleResponseDTO> listerControles() {
        return controleService.listerControles();
    }
}