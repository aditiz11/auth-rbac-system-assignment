package com.example.authrbac.controller;

import com.example.authrbac.dto.*;
import com.example.authrbac.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public AuthResponse register(@RequestBody RegisterRequest request) {
        String msg = authService.register(
                request.getName(),
                request.getEmail(),
                request.getPassword()
        );

        return AuthResponse.builder()
                .message(msg)
                .build();
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {
        String token = authService.login(
                request.getEmail(),
                request.getPassword()
        );

        return AuthResponse.builder()
                .token(token)
                .build();
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/admin-only")
    public String adminApi() {
        return "Only admin can access";
    }

    @PreAuthorize("hasRole('USER')")
    @GetMapping("/user")
    public String userApi() {
        return "User access";
    }
}