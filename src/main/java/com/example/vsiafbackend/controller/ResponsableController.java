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
    private OficinaRepository oficinaRepository; // 👈 Asegúrate de tener esto

    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Responsable responsable) {
        // 👇 ESTA ES LA LÓGICA QUE FALTA O ESTÁ MAL 👇
        if (responsable.getOficinaId() != null) {
            Optional<Oficina> oficinaOpt = oficinaRepository.findById(responsable.getOficinaId());
            if (oficinaOpt.isPresent()) {
                responsable.setOficina(oficinaOpt.get()); // Asignamos la oficina
            } else {
                return ResponseEntity.badRequest().body("La oficina no existe");
            }
        } else {
            return ResponseEntity.badRequest().body("El oficinaId es obligatorio");
        }

        return ResponseEntity.ok(responsableRepository.save(responsable));
    }
}