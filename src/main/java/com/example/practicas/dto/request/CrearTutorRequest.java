package com.example.practicas.dto.request;

import com.example.practicas.entity.Tipo;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
/**
 * DTO de petición para crear un nuevo tutor.
 *
 * <p>Contiene los datos necesarios para registrar un tutor en el sistema.</p>
 *
 * <ul>
 *     <li>{@code nombre}: Nombre del tutor. Obligatorio.</li>
 *     <li>{@code apellido}: Apellido del tutor. Obligatorio.</li>
 *     <li>{@code email}: Correo electrónico del tutor. Obligatorio.</li>
 *     <li>{@code telefono}: Número de teléfono del tutor. Opcional.</li>
 *     <li>{@code tipo}: Tipo de tutor {@link Tipo}. Obligatorio.</li>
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
public class CrearTutorRequest {
    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @NotBlank(message = "El apellido es obligatorio")
    private String apellido;

    @NotBlank(message = "El correo electrónico es obligatorio")
    @Email(message = "Debe tener un formato de correo electrónico válido")
    private String email;

    private String telefono;

    @NotNull(message = "El tipo de tutor es obligatorio")
    private Tipo tipo;

}
