package com.beeguard.authservice.service;

import com.beeguard.authservice.dto.AuthResponse;
import com.beeguard.authservice.dto.SigninRequest;
import com.beeguard.authservice.dto.SignupRequest;
import com.beeguard.authservice.entity.Role;
import com.beeguard.authservice.entity.Utilisateur;
import com.beeguard.authservice.repository.UtilisateurRepository;
import com.beeguard.authservice.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UtilisateurRepository utilisateurRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthResponse signup(SignupRequest request) {
        if (utilisateurRepository.existsByUsername(request.getUsername())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Ce nom d'utilisateur existe deja");
        }
        if (utilisateurRepository.existsByEmail(request.getEmail())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Cet email est deja utilise");
        }

        Role role = (request.getRole() != null) ? request.getRole() : Role.ROLE_APICULTEUR;

        Utilisateur utilisateur = Utilisateur.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(role)
                .build();

        utilisateurRepository.save(utilisateur);

        String token = jwtService.genererToken(utilisateur.getUsername(), role.name());
        return AuthResponse.builder()
                .token(token)
                .username(utilisateur.getUsername())
                .role(role.name())
                .build();
    }

    public AuthResponse signin(SigninRequest request) {
        // Verifie le username et le mot de passe via Spring Security
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        Utilisateur utilisateur = utilisateurRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Utilisateur introuvable"));

        String token = jwtService.genererToken(utilisateur.getUsername(), utilisateur.getRole().name());
        return AuthResponse.builder()
                .token(token)
                .username(utilisateur.getUsername())
                .role(utilisateur.getRole().name())
                .build();
    }
}