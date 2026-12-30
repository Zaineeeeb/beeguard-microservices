package com.example.rucheservice.controller;

import com.example.rucheservice.dto.RucheRequestDTO;
import com.example.rucheservice.dto.RucheResponseDTO;
import com.example.rucheservice.service.RucheService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ruches")
@RequiredArgsConstructor
public class RucheController {

    private final RucheService rucheService;

    @PostMapping
    public RucheResponseDTO creerRuche(@RequestBody RucheRequestDTO dto) {
        return rucheService.creerRuche(dto);
    }

    @GetMapping
    public List<RucheResponseDTO> listerRuches() {
        return rucheService.listerRuches();
    }

    @GetMapping("/{id}")
    public RucheResponseDTO chercherParId(@PathVariable Long id) {
        return rucheService.chercherRucheParId(id);
    }
}