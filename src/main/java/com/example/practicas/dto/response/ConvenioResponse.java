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
public class ConvenioResponse {
    private Long id;
    private EmpresaResponse empresa;
    private EstudianteResponse estudiante;
    private TutorResponse tutorAcademico;
    private TutorResponse tutorEmpresa;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private String estado;
}
