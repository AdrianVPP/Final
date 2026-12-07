package com.example.vsiafbackend.controller;

import com.example.vsiafbackend.model.ActivoFijo;
import com.example.vsiafbackend.repository.ActivoFijoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/activos")
@CrossOrigin(origins = "*")
public class ActivoFijoController {

    @Autowired
    private ActivoFijoRepository activoRepository;

    // GET: Listar todos
    @GetMapping
    public List<ActivoFijo> listar() {
        return activoRepository.findAll();
    }

    // GET: Buscar por ID
    @GetMapping("/{id}")
    public ResponseEntity<ActivoFijo> obtener(@PathVariable Long id) {
        return activoRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST: Crear nuevo
    @PostMapping
    public ResponseEntity<?> crear(@RequestBody ActivoFijo activo) {
        if (activoRepository.existsByCodigo(activo.getCodigo())) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("error", "El código ya existe"));
        }
        activo.setEstado("ELABORADO");
        return ResponseEntity.ok(activoRepository.save(activo));
    }

    // PUT: Actualizar
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @RequestBody ActivoFijo detalles) {
        Optional<ActivoFijo> optional = activoRepository.findById(id);
        if (optional.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        ActivoFijo activo = optional.get();

        // Si está APROBADO, solo permitimos editar ciertos campos
        if ("APROBADO".equals(activo.getEstado())) {
            activo.setDescripcion(detalles.getDescripcion());
            activo.setEstadoActivo(detalles.getEstadoActivo());
            activo.setObservaciones(detalles.getObservaciones());
            activo.setOrgFinanciador(detalles.getOrgFinanciador());
            activo.setNroConvenio(detalles.getNroConvenio());
        } else {
            // Si está ELABORADO, se puede editar todo
            // (Aquí deberías copiar todos los campos, o usar un Mapper)
            // Para simplificar, si el código no cambia, actualizamos todo:
            if (!activo.getCodigo().equals(detalles.getCodigo()) &&
                    activoRepository.existsByCodigo(detalles.getCodigo())) {
                return ResponseEntity.status(HttpStatus.CONFLICT)
                        .body(Map.of("error", "El nuevo código ya existe"));
            }
            detalles.setId(id);
            detalles.setEstado(activo.getEstado());
            activo = detalles;
        }

        return ResponseEntity.ok(activoRepository.save(activo));
    }

    // DELETE: Eliminar (solo si está ELABORADO)
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        Optional<ActivoFijo> optional = activoRepository.findById(id);
        if (optional.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        ActivoFijo activo = optional.get();
        if ("APROBADO".equals(activo.getEstado())) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", "No se puede eliminar un activo APROBADO"));
        }

        activoRepository.delete(activo);
        return ResponseEntity.ok(Map.of("mensaje", "Activo eliminado"));
    }

    // POST: Aprobar
    @PostMapping("/{id}/aprobar")
    public ResponseEntity<?> aprobar(@PathVariable Long id) {
        Optional<ActivoFijo> optional = activoRepository.findById(id);
        if (optional.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        ActivoFijo activo = optional.get();
        activo.setEstado("APROBADO");
        return ResponseEntity.ok(activoRepository.save(activo));
    }
}