package com.example.vsiafbackend.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@Table(name = "grupo_contable")
public class GrupoContable {

    // ¡AQUÍ ESTÁ EL CAMBIO! codcont es la llave primaria
    @Id
    @Column(name = "CODCONT", nullable = false)
    private Integer codcont;

    @Column(name = "NOMBRE", nullable = false, length = 200)
    private String nombre;

    @Column(name = "VIDAUTIL")
    private Integer vidautil; // Ojo: en tu entidad se llama vidautil, no vidaUtil

    @Column(name = "OBSERV", length = 500)
    private String observ;

    @Column(name = "DEPRECIAR")
    private Boolean depreciar = true;

    @Column(name = "ACTUALIZAR")
    private Boolean actualizar = true;

    @Column(name = "FEULT")
    private LocalDate feult;

    @Column(name = "USUAR", length = 50)
    private String usuar;

    @OneToMany(mappedBy = "grupoContable", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Auxiliar> auxiliares = new ArrayList<>();

    public void agregarAuxiliar(Auxiliar auxiliar) {
        auxiliares.add(auxiliar);
    }
}