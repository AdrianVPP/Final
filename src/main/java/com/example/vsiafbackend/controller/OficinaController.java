package com.example.vsiafbackend.controller;

import com.example.vsiafbackend.dto.OficinaRequest;
import com.example.vsiafbackend.model.Oficina;
import com.example.vsiafbackend.model.Responsable;
import com.example.vsiafbackend.repository.OficinaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;
import java.util.Map;
import java.util.List;

@RestController
@RequestMapping("/api/oficinas")
@CrossOrigin(origins = "*")
public class OficinaController {

    @Autowired
    private OficinaRepository oficinaRepository;

    // ENDPOINT: Crear una nueva Oficina con sus Responsables

    // ENDPOINT: Listar todas las oficinas
    @GetMapping
    public List<Oficina> listarOficinas() {
        return oficinaRepository.findAll();
    }

    // ENDPOINT: Actualizar una oficina existente
    @PostMapping
    public ResponseEntity<Oficina> crearOficina(@RequestBody OficinaRequest request) {
        Oficina oficina = new Oficina();
        oficina.setCodigo(request.getCodigo());
        oficina.setNombre(request.getNombre());
        oficina.setObservacion(request.getObservacion());
        oficina.setActivo(true);

        // 🔥 Guardar los responsables anidados
        if (request.getResponsables() != null) {
            for (OficinaRequest.ResponsableRequest respReq : request.getResponsables()) {
                Responsable resp = new Responsable();
                resp.setNombre(respReq.getNombre());
                resp.setCargo(respReq.getCargo());
                resp.setCi(respReq.getCi());
                resp.setExpedido(respReq.getExpedido());
                resp.setEstado(respReq.getEstado());
                oficina.agregarResponsable(resp); // Esto asigna la oficina y lo agrega a la lista
            }
        }
        return ResponseEntity.ok(oficinaRepository.save(oficina));
    }
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarOficina(@PathVariable Long id, @RequestBody OficinaRequest detalles) {
        Optional<Oficina> optional = oficinaRepository.findById(id);
        if (optional.isEmpty()) return ResponseEntity.notFound().build();

        Oficina oficina = optional.get();
        oficina.setNombre(detalles.getNombre());
        oficina.setObservacion(detalles.getObservacion());

        // 🔥 Actualizar la lista de responsables
        if (detalles.getResponsables() != null) {
            oficina.getResponsables().clear();
            for (OficinaRequest.ResponsableRequest respReq : detalles.getResponsables()) {
                Responsable resp = new Responsable();
                resp.setNombre(respReq.getNombre());
                resp.setCargo(respReq.getCargo());
                resp.setCi(respReq.getCi());
                resp.setExpedido(respReq.getExpedido());
                resp.setEstado(respReq.getEstado());
                oficina.agregarResponsable(resp);
            }
        }
        oficinaRepository.save(oficina);
        return ResponseEntity.ok(oficina);
    }
    // ENDPOINT: Eliminar una oficina
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarOficina(@PathVariable Long id) {
        if (!oficinaRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        oficinaRepository.deleteById(id);
        return ResponseEntity.ok(Map.of("mensaje", "Oficina eliminada"));
    }
}