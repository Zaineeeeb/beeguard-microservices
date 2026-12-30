package com.example.rucheservice.controller;

import com.example.rucheservice.entity.Rucher;
import com.example.rucheservice.service.RucheService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ruchers")
@RequiredArgsConstructor
public class RucherController {

    private final RucheService rucheService;

    @PostMapping
    public Rucher creerRucher(@RequestBody Rucher rucher) {
        return rucheService.creerRucher(rucher);
    }

    @GetMapping
    public List<Rucher> listerRuchers() {
        return rucheService.listerRuchers();
    }
}
