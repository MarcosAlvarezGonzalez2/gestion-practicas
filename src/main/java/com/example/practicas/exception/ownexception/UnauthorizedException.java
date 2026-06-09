package com.example.practicas.exception.ownexception;

/**
 * Excepción para accesos no autorizados en el sistema.
 *
 * <p>Se lanza cuando un usuario intenta realizar una operación
 * para la que no tiene los permisos o credenciales necesarios.</p>
 *
 * @see RuntimeException
 * @author
 * @since 1.0
 */
public class UnauthorizedException extends RuntimeException {
    public UnauthorizedException(String message) {
        super(message);
    }
}
