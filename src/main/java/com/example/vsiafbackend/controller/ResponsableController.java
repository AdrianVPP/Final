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

    // ❌ ELIMINA ESTA LÍNEA:
    // @Autowired

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Responsable responsable) {
        // Buscamos la oficina por el ID que envía el frontend
        if (responsable.getOficinaId() != null) {
            Optional<Oficina> oficinaOpt = oficinaRepository.findById(responsable.getOficinaId());
            if (oficinaOpt.isPresent()) {
                responsable.setOficina(oficinaOpt.get()); // 🔥 ASIGNAMOS LA OFICINA
            } else {
                return ResponseEntity.badRequest().body("La oficina no existe");
            }
        } else {
            return ResponseEntity.badRequest().body("El oficinaId es obligatorio");
        }
        return ResponseEntity.ok(responsableRepository.save(responsable));
    }
}