package com.example.vsiafbackend.dto;

import lombok.Data;
import java.util.List;

@Data
public class OficinaRequest {
    private Integer codigo;
    private String nombre;
    private String observacion;

    // Lista de responsables que vienen de la tabla de abajo
    private List<ResponsableRequest> responsables;

    @Data
    public static class ResponsableRequest {
        private String nombre;
        private String cargo;
        private String ci;
        private String expedido;
        private String estado;
    }
}