package com.beeguard.controleservice.service;

import com.beeguard.controleservice.client.RucheClient;
import com.beeguard.controleservice.config.RabbitMQConfig;
import com.beeguard.controleservice.dto.*;
import com.beeguard.controleservice.entity.Controle;
import com.beeguard.controleservice.entity.StatutControle;
import com.beeguard.controleservice.mapper.ControleMapper;
import com.beeguard.controleservice.repository.ControleRepository;
import feign.FeignException;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import tools.jackson.databind.json.JsonMapper;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ControleService {

    private final ControleRepository controleRepository;
    private final ControleMapper controleMapper;
    private final RucheClient rucheClient;
    private final RabbitTemplate rabbitTemplate;
    private final JsonMapper jsonMapper;

    public ControleResponseDTO enregistrerControle(ControleRequestDTO dto) {
        // 1. Appel SYNCHRONE vers ruche-service pour verifier que la ruche existe et lire ses seuils
        RucheDTO ruche;
        try {
            ruche = rucheClient.getRucheById(dto.getRucheId());
        } catch (FeignException.NotFound e) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Impossible d'enregistrer : ruche introuvable (id=" + dto.getRucheId() + ")");
        }

        // 2. Calcul du score de sante, du statut et d'une recommandation metier
        int score = 100;
        StatutControle statut = StatutControle.NORMAL;
        StringBuilder conseil = new StringBuilder();
        String typeAlerte = null;

        if (dto.getTemperature() < ruche.getTempMin() || dto.getTemperature() > ruche.getTempMax()) {
            score -= 35;
            statut = StatutControle.DANGER;
            typeAlerte = "TEMPERATURE_CRITIQUE";
            conseil.append("Temperature hors norme (").append(dto.getTemperature()).append("C). Verifier l'aeration ou l'ombrage. ");
        }

        if (dto.isParasite()) {
            score -= 50;
            statut = StatutControle.DANGER;
            typeAlerte = (typeAlerte == null) ? "PARASITE_DETECTE" : "URGENCE_MULTIPLE";
            conseil.append("Parasite detecte : appliquer un traitement anti-Varroa rapidement. ");
        }

        if (dto.getPoids() >= ruche.getPoidsCible()) {
            if (statut == StatutControle.NORMAL) {
                statut = StatutControle.RECOLTE_PRETE;
                typeAlerte = "RECOLTE_PRETE";
            }
            conseil.append("Poids cible atteint (").append(dto.getPoids()).append(" kg) : le miel est pret pour la recolte ! ");
        }

        if (conseil.isEmpty()) {
            conseil.append("Tout est normal, aucune action requise.");
        }

        // 3. Sauvegarde du controle en base bd_controle
        Controle controle = Controle.builder()
                .rucheId(dto.getRucheId())
                .temperature(dto.getTemperature())
                .poids(dto.getPoids())
                .parasite(dto.isParasite())
                .statut(statut)
                .scoreSante(Math.max(0, score))
                .recommandation(conseil.toString().trim())
                .dateControle(LocalDateTime.now())
                .build();

        Controle sauvegarde = controleRepository.save(controle);

        // 4. Si danger ou recolte prete, on publie un message ASYNCHRONE dans RabbitMQ
        if (statut != StatutControle.NORMAL) {
            AlerteEvent event = AlerteEvent.builder()
                    .rucheId(ruche.getId())
                    .codeRuche(ruche.getCode())
                    .type(typeAlerte)
                    .message("[" + ruche.getCode() + "] " + sauvegarde.getRecommandation())
                    .emailDestinataire(ruche.getEmailApiculteur())
                    .build();

            String jsonMessage = jsonMapper.writeValueAsString(event);
            rabbitTemplate.convertAndSend(
                    RabbitMQConfig.EXCHANGE_NAME,
                    RabbitMQConfig.ROUTING_KEY,
                    jsonMessage
            );
        }

        return controleMapper.versDto(sauvegarde, ruche.getCode());
    }

    public List<ControleResponseDTO> listerControles() {
        return controleRepository.findAll().stream()
                .map(c -> {
                    // Enrichissement par appel synchrone pour afficher le code de la ruche
                    String code = "RUCHE-" + c.getRucheId();
                    try {
                        code = rucheClient.getRucheById(c.getRucheId()).getCode();
                    } catch (Exception ignored) {
                    }
                    return controleMapper.versDto(c, code);
                })
                .toList();
    }
}