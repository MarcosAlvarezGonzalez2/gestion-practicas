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
public class EvaluacionResponse {
    private Long id;
    private ConvenioResponse convenio;
    private Double notaTecnica;
    private Integer notaActitud;
    private Integer notaAsistencia;
    private String comentarios;
    private LocalDate fecha;

}
