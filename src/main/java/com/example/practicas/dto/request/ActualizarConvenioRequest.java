package com.example.practicas.dto.request;

import com.example.practicas.entity.Convenio;
import com.example.practicas.entity.Estado;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * DTO de petición para actualizar un convenio existente.
 *
 * <p>Contiene los campos modificables de la entidad {@link Convenio}.
 * Todos los campos son opcionales; solo se actualizarán los que se envíen en la petición.</p>
 *
 * <ul>
 *     <li>{@code fechaInicio}: Nueva fecha de inicio del convenio.</li>
 *     <li>{@code fechaFin}: Nueva fecha de fin del convenio.</li>
 *     <li>{@code estado}: Nuevo estado del convenio {@link Estado}.</li>
 * </ul>
 *
 * @see Estado
 * @author
 * @since 1.0
 */

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ActualizarConvenioRequest {
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private Estado estado;
}
