package com.beeguard.authservice.controller;

import com.beeguard.authservice.dto.AuthResponse;
import com.beeguard.authservice.dto.SigninRequest;
import com.beeguard.authservice.dto.SignupRequest;
import com.beeguard.authservice.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/signup")
    public AuthResponse signup(@RequestBody SignupRequest request) {
        return authService.signup(request);
    }

    @PostMapping("/signin")
    public AuthResponse signin(@RequestBody SigninRequest request) {
        return authService.signin(request);
    }
}