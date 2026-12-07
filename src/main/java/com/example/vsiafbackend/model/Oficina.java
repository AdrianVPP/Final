package com.example.vsiafbackend.model;

import jakarta.persistence.*;
import lombok.Data;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
public class Oficina {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Integer codigo;

    @Column(nullable = false)
    private String nombre;

    @Column(length = 500)
    private String observacion;

    private Boolean activo = true;

    @OneToMany(mappedBy = "oficina", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<Responsable> responsables = new ArrayList<>(); // 👈 Inicializada

    public void agregarResponsable(Responsable responsable) {
        responsables.add(responsable);
        responsable.setOficina(this);
    }
}