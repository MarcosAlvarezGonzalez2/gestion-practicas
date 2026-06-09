package com.example.practicas.dto.response;

import com.example.practicas.entity.Tipo;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
/**
 * DTO de respuesta con los datos de un tutor.
 *
 * <p>Devuelve la información de un tutor registrado en el sistema.</p>
 *
 * <ul>
 *     <li>{@code id}: Identificador único del tutor.</li>
 *     <li>{@code nombre}: Nombre del tutor.</li>
 *     <li>{@code apellido}: Apellido del tutor.</li>
 *     <li>{@code email}: Correo electrónico del tutor.</li>
 *     <li>{@code telefono}: Número de teléfono del tutor.</li>
 *     <li>{@code tipo}: Tipo de tutor {@link Tipo}.</li>
 * </ul>
 *
 * @see Tipo
 * @author
 * @since 1.0
 */
@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TutorResponse {
    private Long id;
    private String nombre;
    private String apellido;
    private String email;
    private String telefono;
    private Tipo tipo;
}
