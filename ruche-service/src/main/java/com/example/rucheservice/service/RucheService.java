package com.example.rucheservice.service;

import com.example.rucheservice.dto.RucheRequestDTO;
import com.example.rucheservice.dto.RucheResponseDTO;
import com.example.rucheservice.entity.Ruche;
import com.example.rucheservice.entity.Rucher;
import com.example.rucheservice.mapper.RucheMapper;
import com.example.rucheservice.repository.RucheRepository;
import com.example.rucheservice.repository.RucherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RucheService {

    private final RucheRepository rucheRepository;
    private final RucherRepository rucherRepository;
    private final RucheMapper rucheMapper;

    public Rucher creerRucher(Rucher rucher) {
        return rucherRepository.save(rucher);
    }

    public List<Rucher> listerRuchers() {
        return rucherRepository.findAll();
    }

    public RucheResponseDTO creerRuche(RucheRequestDTO dto) {
        // On verifie d'abord que le rucher associe existe bien en base
        Rucher rucher = rucherRepository.findById(dto.getRucherId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Rucher introuvable avec l'id : " + dto.getRucherId()));

        Ruche ruche = rucheMapper.versEntite(dto, rucher);
        Ruche enregistree = rucheRepository.save(ruche);
        return rucheMapper.versDto(enregistree);
    }

    public List<RucheResponseDTO> listerRuches() {
        return rucheRepository.findAll()
                .stream()
                .map(rucheMapper::versDto)
                .toList();
    }

    public RucheResponseDTO chercherRucheParId(Long id) {
        Ruche ruche = rucheRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Ruche introuvable avec l'id : " + id));
        return rucheMapper.versDto(ruche);
    }
}
