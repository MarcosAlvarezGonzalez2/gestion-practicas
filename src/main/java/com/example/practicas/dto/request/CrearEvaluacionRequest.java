package com.example.practicas.dto.request;

import com.example.practicas.entity.Convenio;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
/**
 * DTO de petición para crear una nueva evaluación.
 *
 * <p>Contiene los datos necesarios para registrar la evaluación de un convenio.</p>
 *
 * <ul>
 *     <li>{@code convenioID}: ID del convenio asociado a la evaluación. Obligatorio.</li>
 *     <li>{@code notaTecnica}: Nota técnica del estudiante, entre 0 y 10. Obligatoria.</li>
 *     <li>{@code notaActitud}: Nota de actitud del estudiante, entre 0 y 10. Opcional.</li>
 *     <li>{@code notaAsistencia}: Nota de asistencia del estudiante, entre 0 y 10. Opcional.</li>
 *     <li>{@code comentarios}: Comentarios adicionales sobre la evaluación. Opcional.</li>
 *     <li>{@code fecha}: Fecha de la evaluación. Opcional.</li>
 * </ul>
 *
 * @see com.example.practicas.entity.Convenio
 * @author
 * @since 1.0
 */
@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CrearEvaluacionRequest {

    @NotNull(message = "El ID del convenio es obligatorio")
    @Positive(message = "El ID del convenio debe ser un valor positivo")
    private Long convenioID;

    @NotNull(message = "La nota técnica es obligatoria")
    @DecimalMin(value = "0.0", message = "La nota técnica no puede ser inferior a 0")
    @DecimalMax(value = "10.0", message = "La nota técnica no puede ser superior a 10")
    private Double notaTecnica;

    @Min(value = 0, message = "La nota de actitud no puede ser inferior a 0")
    @Max(value = 10, message = "La nota de actitud no puede ser superior a 10")
    private Integer notaActitud;

    @Min(value = 0, message = "La nota de asistencia no puede ser inferior a 0")
    @Max(value = 10, message = "La nota de asistencia no puede ser superior a 10")
    private Integer notaAsistencia;

    private String comentarios;
    private LocalDate fecha;
}
