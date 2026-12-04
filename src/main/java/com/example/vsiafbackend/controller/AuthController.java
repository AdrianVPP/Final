package com.example.vsiafbackend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credenciales) {
        String usuario = credenciales.get("usuario");
        String password = credenciales.get("password");

        // Simulamos un usuario admin con contraseña 1234
        if ("admin".equals(usuario) && "1234".equals(password)) {
            return ResponseEntity.ok(Map.of("mensaje", "Login exitoso", "usuario", usuario));
        } else {
            return ResponseEntity.status(401).body("Credenciales incorrectas");
        }
    }
}