package com.example.vsiafbackend.model;

import jakarta.persistence.*;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Data
public class Responsable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String cargo;
    private String ci;
    private String expedido;
    private String estado = "ACTIVO";

    // 👇 AGREGA ESTAS DOS LÍNEAS 👇
    @Transient
    private Long oficinaId;

    @ManyToOne
    @JoinColumn(name = "oficina_id")
    @JsonIgnore
    private Oficina oficina;
}