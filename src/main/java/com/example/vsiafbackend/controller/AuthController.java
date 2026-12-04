package com.example.vsiafbackend.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*") // O usa tu configuración de CorsConfig
public class AuthController {

    // DTO interno para recibir el JSON exacto de Angular
    public record LoginRequest(String usuario, String password) {}

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        // Valida que los campos no sean nulos y coincidan EXACTAMENTE
        if ("admin".equals(request.usuario()) && "1234".equals(request.password())) {
            return ResponseEntity.ok(Map.of(
                    "mensaje", "Login exitoso",
                    "usuario", "admin"
                    // Aquí podrías devolver un Token si lo tuvieras
            ));
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(Map.of("error", "Credenciales incorrectas"));
    }
}