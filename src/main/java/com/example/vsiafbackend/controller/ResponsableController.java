package com.example.vsiafbackend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;

import com.example.vsiafbackend.model.Responsable;
import com.example.vsiafbackend.repository.ResponsableRepository;

@RestController
@RequestMapping("/api/responsables")

public class ResponsableController {

    @Autowired
    private ResponsableRepository responsableRepository;

    // POST: Crear un responsable nuevo
    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Responsable responsable) {
        return ResponseEntity.ok(responsableRepository.save(responsable));
    }

    // PUT: Actualizar un responsable
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @RequestBody Responsable detalles) {
        Optional<Responsable> optional = responsableRepository.findById(id);

        if (optional.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Responsable r = optional.get();
        r.setNombre(detalles.getNombre());
        r.setCargo(detalles.getCargo());
        r.setCi(detalles.getCi());
        r.setExpedido(detalles.getExpedido());
        r.setEstado(detalles.getEstado());

        responsableRepository.save(r);
        return ResponseEntity.ok(r);
    }
}