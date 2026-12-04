package com.example.vsiafbackend.model;

import jakarta.persistence.*;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Data
public class Auxiliar {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonIgnore // <-- Oculta el ID del JSON
    private Long id;

    private Integer codigo; // <-- Este SÍ se muestra
    private String nombreAuxiliar; // <-- Este SÍ se muestra

    @JsonIgnore // <-- Oculta "vigente" del JSON
    private Boolean vigente = true;

    @ManyToOne
    @JoinColumn(name = "grupo_id")
    @JsonIgnore // <-- Oculta el grupo padre del JSON
    private GrupoContable grupoContable;
}