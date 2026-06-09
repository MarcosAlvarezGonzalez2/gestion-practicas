package com.example.practicas.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SeguimientoResponse {
    private Long id;
    private ConvenioResponse convenio;
    private LocalDate fecha;
    private String descripcion;
    private Integer horasRealizadas;
    private String observaciones;
}
