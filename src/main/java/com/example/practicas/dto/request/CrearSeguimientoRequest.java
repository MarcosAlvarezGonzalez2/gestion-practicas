package com.example.practicas.dto.request;

import com.example.practicas.entity.Convenio;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
/**
 * DTO de petición para crear un nuevo seguimiento.
 *
 * <p>Contiene los datos necesarios para registrar el seguimiento de un convenio.</p>
 *
 * <ul>
 *     <li>{@code convenioID}: ID del convenio asociado al seguimiento. Obligatorio.</li>
 *     <li>{@code fecha}: Fecha en la que se realiza el seguimiento. Obligatoria.</li>
 *     <li>{@code descripcion}: Descripción de las actividades realizadas. Obligatoria.</li>
 *     <li>{@code horasRealizadas}: Número de horas realizadas en el seguimiento. Obligatorio.</li>
 *     <li>{@code observaciones}: Observaciones adicionales sobre el seguimiento. Opcional.</li>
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
public class CrearSeguimientoRequest {
    @NotNull(message = "El ID del convenio es obligatorio")
    @Positive(message = "El ID del convenio debe ser un valor positivo")
    private Long convenioID;

    @NotNull(message = "La fecha es obligatoria")
    private LocalDate fecha;

    @NotBlank(message = "La descripción es obligatoria")
    private String descripcion;

    @NotNull(message = "Las horas realizadas son obligatorias")
    @PositiveOrZero(message = "Las horas realizadas deben ser un valor igual o superior a 0")
    private Integer horasRealizadas;
    private String observaciones;
}
