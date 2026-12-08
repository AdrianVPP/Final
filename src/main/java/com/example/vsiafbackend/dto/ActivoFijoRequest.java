package com.example.vsiafbackend.dto;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class ActivoFijoRequest {
    private String unidad;
    private Integer entidad;
    private String codigo;
    private Double codcont;
    private Double codaux;
    private Double vidautil;
    private String descrip;
    private Double costo;
    private Double depacu;
    private Integer mes;
    private Integer ano;
    private String bRev;
    private Integer dia;
    private Double codofic;
    private Double codresp;
    private String observ;
    private Double diaAnt;
    private Double mesAnt;
    private Double anoAnt;
    private Double vutAnt;
    private Double costoAnt;
    private String bandUfv;
    private Double codestado;
    private Integer codRube;
    private Integer nroConv;
    private Integer orgFin;
    private LocalDate feult;
    private String usuAr;
    private Double apiEstado;
    private String codigosec;
    private Integer banderas;
    private LocalDateTime fecMod;
    private String usuMod;

}
