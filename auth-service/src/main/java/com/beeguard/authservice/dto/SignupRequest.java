package com.beeguard.authservice.dto;

import com.beeguard.authservice.entity.Role;
import lombok.Data;

@Data
public class SignupRequest {
    private String username;
    private String email;
    private String password;
    private Role role; // Optionnel : par defaut ROLE_APICULTEUR
}