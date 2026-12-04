package com.example.vsiafbackend.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class ActivoFijoRequest {
    private String codigoActivo;
    private String descripcion;
    private LocalDate fechaAlta;
    private Double valor;

    private Long grupoId;
    private Long oficinaId;
    private Long responsableId;
}