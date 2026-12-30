package com.beeguard.alerteservice.service;

import com.beeguard.alerteservice.config.RabbitMQConfig;
import com.beeguard.alerteservice.dto.AlerteEvent;
import com.beeguard.alerteservice.dto.AlerteResponseDTO;
import com.beeguard.alerteservice.entity.Alerte;
import com.beeguard.alerteservice.mapper.AlerteMapper;
import com.beeguard.alerteservice.repository.AlerteRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.http.HttpStatus;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import tools.jackson.databind.json.JsonMapper;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class AlerteService {

    private final AlerteRepository alerteRepository;
    private final AlerteMapper alerteMapper;
    private final JavaMailSender mailSender;
    private final JsonMapper jsonMapper;

    // Ecoute en permanence la file RabbitMQ : des qu'un message arrive, cette methode s'execute
    @RabbitListener(queues = RabbitMQConfig.QUEUE_NAME)
    public void traiterMessageAlerte(String jsonMessage) {
        AlerteEvent event = jsonMapper.readValue(jsonMessage, AlerteEvent.class);

        // Action 1 : Enregistrer la notification dans la base de donnees MySQL (bd_alerte)
        Alerte alerte = Alerte.builder()
                .rucheId(event.getRucheId())
                .codeRuche(event.getCodeRuche())
                .typeAlerte(event.getType())
                .message(event.getMessage())
                .emailDestinataire(event.getEmailDestinataire())
                .resolu(false)
                .dateCreation(LocalDateTime.now())
                .build();

        alerteRepository.save(alerte);

        // Action 2 : Envoyer un vrai email a l'apiculteur (visible dans Mailpit)
        try {
            SimpleMailMessage email = new SimpleMailMessage();
            email.setFrom("noreply@beeguard.tn");
            email.setTo(event.getEmailDestinataire());
            email.setSubject("[BeeGuard] Alerte " + event.getType() + " - " + event.getCodeRuche());
            email.setText("Bonjour,\n\nUne alerte vient d'etre detectee sur votre ruche "
                    + event.getCodeRuche() + " :\n\n"
                    + event.getMessage()
                    + "\n\nMerci d'intervenir rapidement.\nL'equipe BeeGuard");
            mailSender.send(email);
        } catch (Exception e) {
            log.warn("Alerte enregistree en base, mais echec de l'envoi email : {}", e.getMessage());
        }
    }

    public List<AlerteResponseDTO> listerToutes() {
        return alerteRepository.findAll().stream().map(alerteMapper::versDto).toList();
    }

    public List<AlerteResponseDTO> listerNonResolues() {
        return alerteRepository.findByResoluFalse().stream().map(alerteMapper::versDto).toList();
    }

    public AlerteResponseDTO marquerCommeResolue(Long id) {
        Alerte alerte = alerteRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Alerte introuvable avec l'id : " + id));
        alerte.setResolu(true);
        return alerteMapper.versDto(alerteRepository.save(alerte));
    }
}
