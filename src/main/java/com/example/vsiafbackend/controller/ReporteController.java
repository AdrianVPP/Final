package com.example.vsiafbackend.controller;

import com.example.vsiafbackend.model.ActivoFijo;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/reportes")
@CrossOrigin(origins = "*")
public class ReporteController {

    @PersistenceContext
    private EntityManager entityManager;

    // ENDPOINT: GET /api/reportes?grupoId=1&oficinaId=2
    @GetMapping
    public ResponseEntity<List<ActivoFijo>> generarReporte(
            @RequestParam(required = false) Integer grupoId,
            @RequestParam(required = false) Integer auxiliarId,
            @RequestParam(required = false) Integer oficinaId,
            @RequestParam(required = false) Integer responsableId,
            @RequestParam(required = false) String activoNombre,
            @RequestParam(required = false) Integer anioInicio,
            @RequestParam(required = false) Integer anioFin
    ) {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<ActivoFijo> query = cb.createQuery(ActivoFijo.class);
        Root<ActivoFijo> root = query.from(ActivoFijo.class);

        // Lista de condiciones (filtros) que se van acumulando
        List<Predicate> predicates = new ArrayList<>();

        // Filtro por Grupo Contable
        if (grupoId != null) {
            predicates.add(cb.equal(root.get("grupoContable").get("id"), grupoId));
        }

        // Filtro por Oficina
        if (oficinaId != null) {
            predicates.add(cb.equal(root.get("oficina").get("id"), oficinaId));
        }

        // Filtro por Responsable
        if (responsableId != null) {
            predicates.add(cb.equal(root.get("responsable").get("id"), responsableId));
        }

        // Filtro por texto en la descripción del activo
        if (activoNombre != null && !activoNombre.isEmpty()) {
            predicates.add(cb.like(cb.lower(root.get("descripcion")), "%" + activoNombre.toLowerCase() + "%"));
        }

        // Filtros por rango de años (Fecha de Alta)
        if (anioInicio != null) {
            predicates.add(cb.greaterThanOrEqualTo(root.get("fechaAlta"), cb.literal(java.time.LocalDate.of(anioInicio, 1, 1))));
        }
        if (anioFin != null) {
            predicates.add(cb.lessThanOrEqualTo(root.get("fechaAlta"), cb.literal(java.time.LocalDate.of(anioFin, 12, 31))));
        }

        // Unir todos los filtros con un AND
        query.where(cb.and(predicates.toArray(new Predicate[0])));

        List<ActivoFijo> resultados = entityManager.createQuery(query).getResultList();
        return ResponseEntity.ok(resultados);
    }
}