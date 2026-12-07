package com.example.vsiafbackend.controller;

import com.example.vsiafbackend.model.Oficina;
import com.example.vsiafbackend.model.Responsable;
import com.example.vsiafbackend.repository.OficinaRepository;
import com.example.vsiafbackend.repository.ResponsableRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;

@RestController
@RequestMapping("/api/responsables")
@CrossOrigin(origins = "*")
public class ResponsableController {

    @Autowired
    private ResponsableRepository responsableRepository;

    @Autowired
    private OficinaRepository oficinaRepository;

    // POST: Crear un responsable nuevo y asignarlo a una oficina
    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Responsable responsable) {
        // Si el frontend envía el oficinaId, buscamos la oficina y la asignamos
        if (responsable.getOficinaId() != null) {
            Optional<Oficina> oficinaOpt = oficinaRepository.findById(responsable.getOficinaId());
            if (oficinaOpt.isPresent()) {
                responsable.setOficina(oficinaOpt.get());
            } else {
                return ResponseEntity.badRequest().body("La oficina no existe");
            }
        } else {
            return ResponseEntity.badRequest().body("El oficinaId es obligatorio");
        }
        return ResponseEntity.ok(responsableRepository.save(responsable));
    }

    // PUT: Actualizar un responsable existente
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

        // Si se envía un nuevo oficinaId, actualizamos la relación
        if (detalles.getOficinaId() != null) {
            Optional<Oficina> oficinaOpt = oficinaRepository.findById(detalles.getOficinaId());
            oficinaOpt.ifPresent(r::setOficina);
        }

        return ResponseEntity.ok(responsableRepository.save(r));
    }
}