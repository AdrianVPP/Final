package com.example.vsiafbackend.controller;

import com.example.vsiafbackend.dto.OficinaRequest;
import com.example.vsiafbackend.model.Oficina;
import com.example.vsiafbackend.model.Responsable;
import com.example.vsiafbackend.repository.OficinaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/oficinas")
@CrossOrigin(origins = "*")
public class OficinaController {

    @Autowired
    private OficinaRepository repository;

    // ENDPOINT: Crear una nueva Oficina con sus Responsables
    @PostMapping
    public ResponseEntity<Oficina> crearOficina(@RequestBody OficinaRequest request) {
        Oficina oficina = new Oficina();
        oficina.setCodigo(request.getCodigo());
        oficina.setNombre(request.getNombre());
        oficina.setObservacion(request.getObservacion());

        // Procesar la lista de responsables que viene del frontend
        if (request.getResponsables() != null) {
            for (OficinaRequest.ResponsableRequest respReq : request.getResponsables()) {
                Responsable resp = new Responsable();
                resp.setNombre(respReq.getNombre());
                resp.setCargo(respReq.getCargo());
                resp.setCi(respReq.getCi());
                resp.setExpedido(respReq.getExpedido());

                // Si no envían estado, por defecto será ACTIVO
                if (respReq.getEstado() != null) {
                    resp.setEstado(respReq.getEstado());
                }

                // Agregamos el responsable a la oficina (esto crea la relación)
                oficina.agregarResponsable(resp);
            }
        }

        // Guardamos la oficina y automáticamente se guardan sus responsables
        return ResponseEntity.ok(repository.save(oficina));
    }

    // ENDPOINT: Listar todas las oficinas
    @GetMapping
    public List<Oficina> listarOficinas() {
        return repository.findAll();
    }
}