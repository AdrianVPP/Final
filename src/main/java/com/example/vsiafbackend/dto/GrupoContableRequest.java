package com.example.vsiafbackend.dto;

import lombok.Data;
import java.time.LocalDate;
import java.util.List;

@Data
public class GrupoContableRequest {
    private Integer codcont;
    private String nombre;
    private Integer vidaUtil;
    private String observ;
    private Boolean depreciar;
    private Boolean actualizar;
    private LocalDate feult;
    private String usuari;

    private List<AuxiliarRequest> auxiliares;

    @Data
    public static class AuxiliarRequest {
        private String codigoAuxiliar;
        private String nombreAuxiliar;
    }
}