package com.example.vsiafbackend.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    public record LoginRequest(String usuario, String password) {}

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        // FORZAMOS la validación a "admin" / "admin"
        if ("admin".equals(request.usuario()) && "admin".equals(request.password())) {
            return ResponseEntity.ok(Map.of("mensaje", "Login exitoso", "usuario", "admin"));
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(Map.of("error", "Credenciales incorrectas"));
    }
}