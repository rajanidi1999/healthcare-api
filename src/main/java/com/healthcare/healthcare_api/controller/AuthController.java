package com.healthcare.healthcare_api.controller;

import com.healthcare.healthcare_api.security.JwtService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final JwtService jwtService;

    public AuthController(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody Map<String, String> request) {

        String username = request.get("username");
        String password = request.get("password");

          if ("admin".equals(username) && "admin123".equals(password)) {
    String token = jwtService.generateToken(username, "ADMIN");
    return Map.of("token", token);
}

        throw new RuntimeException("Invalid username or password");
    }
}