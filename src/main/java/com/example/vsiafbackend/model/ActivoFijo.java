package com.example.vsiafbackend.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Data
public class ActivoFijo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String codigoActivo; // Ej: AF-001
    private String descripcion;
    private LocalDate fechaAlta;
    private Double valor;

    // Relaciones con las otras tablas
    @ManyToOne
    @JoinColumn(name = "grupo_id")
    private GrupoContable grupoContable;

    @ManyToOne
    @JoinColumn(name = "oficina_id")
    private Oficina oficina;

    @ManyToOne
    @JoinColumn(name = "responsable_id")
    private Responsable responsable;
}