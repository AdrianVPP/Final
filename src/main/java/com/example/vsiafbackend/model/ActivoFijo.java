package com.example.vsiafbackend.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Data
@Table(name = "activo_fijo")
public class ActivoFijo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false, length = 50)
    private String codigo;

    @Column(length = 50)
    private String codigoAdi;

    // Fecha de incorporación (se llena desde el frontend con dia, mes, anio)
    private LocalDate fechaIncorporacion;

    @Column(length = 200)
    private String descripcion;

    @ManyToOne
    @JoinColumn(name = "grupo_id")
    private GrupoContable grupoContable;

    @ManyToOne
    @JoinColumn(name = "auxiliar_id")
    private Auxiliar auxiliar;

    @ManyToOne
    @JoinColumn(name = "oficina_id")
    private Oficina oficina;

    @ManyToOne
    @JoinColumn(name = "responsable_id")
    private Responsable responsable;

    @Column(length = 100)
    private String cargo;

    @Column(length = 20)
    private String estadoActivo; // Bueno, Regular, Malo

    @Column(length = 500)
    private String observaciones;

    private Boolean depreciar = false;
    private Boolean actualizar = false;

    @Column(length = 100)
    private String idBien;

    @Column(length = 100)
    private String orgFinanciador;
    @Column(length = 100)
    private String nroConvenio;

    // Datos financieros
    private Double costoInicial;
    private Double depAcuInicial;
    private Double factorActual;
    private Double valorActual;
    private Double vidaAnios;
    private Integer vidaDias;
    private Double porcDep;
    private Double depGestion;
    private Double depAcumulada;
    private Double valorNeto;

    // Calculados a
    private Integer calcDia;
    private Integer calcMes;
    private Integer calcAnio;
    private Double ufv;

    // Estado del registro
    @Column(length = 20)
    private String estado = "ELABORADO"; // ELABORADO | APROBADO

    private Boolean incEspecial = false;
}