package com.example.practicas.dto.request;


import com.example.practicas.entity.Estudiante;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO de petición para actualizar un estudiante existente.
 *
 * <p>Contiene los campos modificables de la entidad {@link Estudiante}.
 * Todos los campos son opcionales; solo se actualizarán los que se envíen en la petición.</p>
 *
 * <ul>
 *     <li>{@code email}: Nuevo correo electrónico del estudiante.</li>
 *     <li>{@code telefono}: Nuevo número de teléfono del estudiante.</li>
 *     <li>{@code cicloFormativo}: Nuevo ciclo formativo en el que está matriculado.</li>
 *     <li>{@code curso}: Nuevo curso académico del estudiante.</li>
 * </ul>
 *
 * @see Estudiante
 * @author
 * @since 1.0
 */

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ActualizarEstudianteRequest {
    private String email;
    private String telefono;
    private String cicloFormativo;
    private String curso;
}
