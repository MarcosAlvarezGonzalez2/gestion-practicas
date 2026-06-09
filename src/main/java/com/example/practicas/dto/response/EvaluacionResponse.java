package com.example.practicas.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
/**
 * DTO de respuesta con los datos de una evaluación.
 *
 * <p>Devuelve la información de una evaluación registrada en el sistema,
 * incluyendo el convenio asociado mapeado a su DTO de respuesta.</p>
 *
 * <ul>
 *     <li>{@code id}: Identificador único de la evaluación.</li>
 *     <li>{@code convenio}: Datos del convenio asociado a la evaluación.</li>
 *     <li>{@code notaTecnica}: Nota técnica del estudiante, entre 0 y 10.</li>
 *     <li>{@code notaActitud}: Nota de actitud del estudiante, entre 0 y 10.</li>
 *     <li>{@code notaAsistencia}: Nota de asistencia del estudiante, entre 0 y 10.</li>
 *     <li>{@code comentarios}: Comentarios adicionales sobre la evaluación.</li>
 *     <li>{@code fecha}: Fecha en la que se realizó la evaluación.</li>
 * </ul>
 *
 * @see ConvenioResponse
 * @author
 * @since 1.0
 */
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
