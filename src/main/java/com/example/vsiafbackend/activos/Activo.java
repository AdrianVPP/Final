package com.example.vsiafbackend.activos;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "activos_registro")
public class Activo {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(nullable = false, unique = true)
    public String codigo;
    public String codigoAdi;

    @Column(nullable = false)
    public LocalDate fechaIncorporacion;
    public Double indiceUfv;

    @Column(nullable = false, length = 500)
    public String descripcion;

    public Long grupoId;
    public Long auxiliarId;
    public Long oficinaId;
    public Long responsableId;
    public String cargo;

    public String estadoActivo;            // Bueno | Regular | Malo
    @Column(length = 500)
    public String observaciones;

    public Boolean depreciar = true;
    public Boolean actualizar = true;

    public String idBien;                  // RUBE (opcional)
    public String orgFinanciador;
    public String nroConvenio;

    public Double costoInicial = 0.0;
    public Double depAcuInicial = 0.0;
    public Double vidaAnios;
    public Double porcDep;

    @Column(nullable = false)
    public String estado = "ELABORADO";    // ELABORADO | APROBADO
    public Boolean incEspecial = false;
}