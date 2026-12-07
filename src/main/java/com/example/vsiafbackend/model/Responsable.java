package com.example.vsiafbackend.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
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

    // 👇 Y AGREGA ESTOS MÉTODOS MANUALMENTE 👇
    public Long getOficinaId() {
        return oficinaId;
    }

    public void setOficinaId(Long oficinaId) {
        this.oficinaId = oficinaId;
    }

    @ManyToOne
    @JoinColumn(name = "oficina_id")
    @JsonIgnore
    private Oficina oficina;
}