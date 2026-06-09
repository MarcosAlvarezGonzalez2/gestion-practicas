package com.example.practicas.security.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO de respuesta para la autenticación.
 *
 * <p>Devuelve el token JWT generado tras un inicio de sesión o registro exitoso.</p>
 *
 * <ul>
 *     <li>{@code token} : Token JWT para autenticar las peticiones posteriores.</li>
 * </ul>
 *
 * @author
 * @since 1.0
 */
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class AuthResponse {
    private String token;
}
