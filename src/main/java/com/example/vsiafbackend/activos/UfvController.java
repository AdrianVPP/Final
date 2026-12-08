package com.example.vsiafbackend.activos;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Map;

@RestController
@RequestMapping("/api/ufv")
public class UfvController {

    public record NuevoIndice(LocalDate fecha, Double valor) {}

    private final UfvRepo repo;

    public UfvController(UfvRepo repo) {
        this.repo = repo;
    }

    @GetMapping
    public ResponseEntity<?> porFecha(@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fecha) {
        Ufv exacto = repo.findByFecha(fecha).orElse(null);
        if (exacto != null) return respuesta(fecha, exacto.valor);

        Ufv antes = repo.findFirstByFechaLessThanOrderByFechaDesc(fecha).orElse(null);
        Ufv despues = repo.findFirstByFechaGreaterThanOrderByFechaAsc(fecha).orElse(null);

        if (antes != null && despues != null) {
            double total = ChronoUnit.DAYS.between(antes.fecha, despues.fecha);
            double pasado = ChronoUnit.DAYS.between(antes.fecha, fecha);
            return respuesta(fecha, antes.valor + (despues.valor - antes.valor) * pasado / total);
        }
        if (antes != null) return respuesta(fecha, antes.valor);
        if (despues != null) return respuesta(fecha, despues.valor);
        return ResponseEntity.status(404).body(Map.of("mensaje", "No hay índices UFV cargados"));
    }

    // Carga o actualiza el índice de un día (el manual indica actualizarlos cada mes)
    @PostMapping
    public ResponseEntity<?> guardar(@RequestBody NuevoIndice n) {
        if (n.fecha() == null || n.valor() == null || n.valor() <= 0)
            return ResponseEntity.status(400).body(Map.of("mensaje", "Fecha y valor son obligatorios"));
        Ufv u = repo.findByFecha(n.fecha()).orElseGet(Ufv::new);
        u.fecha = n.fecha();
        u.valor = n.valor();
        repo.save(u);
        return respuesta(u.fecha, u.valor);
    }

    private ResponseEntity<Object> respuesta(LocalDate fecha, double valor) {
        double redondeado = Math.round(valor * 100000d) / 100000d;
        return ResponseEntity.ok(Map.of("fecha", fecha.toString(), "indice", redondeado));
    }
}