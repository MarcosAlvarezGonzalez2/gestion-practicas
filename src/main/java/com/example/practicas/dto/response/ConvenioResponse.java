package com.example.practicas.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
/**
 * DTO de respuesta con los datos de un convenio.
 *
 * <p>Devuelve la información completa de un convenio, incluyendo
 * las entidades relacionadas ya mapeadas a sus respectivos DTOs de respuesta.</p>
 *
 * <ul>
 *     <li>{@code id}: Identificador único del convenio.</li>
 *     <li>{@code empresa}: Datos de la empresa participante.</li>
 *     <li>{@code estudiante}: Datos del estudiante asociado.</li>
 *     <li>{@code tutorAcademico}: Datos del tutor académico responsable.</li>
 *     <li>{@code tutorEmpresa}: Datos del tutor de empresa responsable.</li>
 *     <li>{@code fechaInicio}: Fecha de inicio del convenio.</li>
 *     <li>{@code fechaFin}: Fecha de fin del convenio.</li>
 *     <li>{@code estado}: Estado actual del convenio.</li>
 * </ul>
 *
 * @see EmpresaResponse
 * @see EstudianteResponse
 * @see TutorResponse
 * @author
 * @since 1.0
 */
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
