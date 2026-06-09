package com.example.practicas.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
/**
 * DTO de respuesta con los datos de un seguimiento.
 *
 * <p>Devuelve la información de un seguimiento registrado en el sistema,
 * incluyendo el convenio asociado mapeado a su DTO de respuesta.</p>
 *
 * <ul>
 *     <li>{@code id}: Identificador único del seguimiento.</li>
 *     <li>{@code convenio}: Datos del convenio asociado al seguimiento.</li>
 *     <li>{@code fecha}: Fecha en la que se realizó el seguimiento.</li>
 *     <li>{@code descripcion}: Descripción de las actividades realizadas.</li>
 *     <li>{@code horasRealizadas}: Número de horas realizadas en el seguimiento.</li>
 *     <li>{@code observaciones}: Observaciones adicionales sobre el seguimiento.</li>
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
public class SeguimientoResponse {
    private Long id;
    private ConvenioResponse convenio;
    private LocalDate fecha;
    private String descripcion;
    private Integer horasRealizadas;
    private String observaciones;
}
