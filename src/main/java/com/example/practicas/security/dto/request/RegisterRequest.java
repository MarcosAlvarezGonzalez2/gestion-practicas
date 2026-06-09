package com.example.practicas.security.dto.request;


import com.example.practicas.entity.Rol;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO de petición para el registro de un nuevo usuario.
 *
 * <p>Contiene los datos necesarios para crear una cuenta de usuario en el sistema.</p>
 *
 * <ul>
 *     <li>{@code usuario}: Nombre de usuario. Único en el sistema.</li>
 *     <li>{@code password}: Contraseña del usuario.</li>
 *     <li>{@code email}: Correo electrónico del usuario.</li>
 *     <li>{@code role}: Rol asignado al usuario {@link Rol}.</li>
 * </ul>
 *
 * @see Rol
 * @author
 * @since 1.0
 */
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class RegisterRequest {
    private String usuario;
    private String password;
    private String email;
    private Rol role;
}
