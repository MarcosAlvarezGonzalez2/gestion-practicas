package com.example.practicas.security.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
/**
 * DTO de petición para el inicio de sesión.
 *
 * <p>Contiene las credenciales necesarias para autenticar a un usuario.</p>
 *
 * <ul>
 *     <li>{@code usuario}: Nombre de usuario para la autenticación.</li>
 *     <li>{@code password}: Contraseña del usuario.</li>
 * </ul>
 *
 * @author
 * @since 1.0
 */
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class LoginRequest {
    private String usuario;
    private String password;
}
