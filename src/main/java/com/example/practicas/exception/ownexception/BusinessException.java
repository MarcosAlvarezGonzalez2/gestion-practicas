package com.example.practicas.exception.ownexception;
/**
 * Excepción de negocio para errores controlados de la aplicación.
 *
 * <p>Se lanza cuando se produce una violación de las reglas de negocio,
 * como datos duplicados, estados inválidos o recursos no encontrados.</p>
 *
 * @see RuntimeException
 * @author
 * @since 1.0
 */
public class BusinessException extends RuntimeException {
    public BusinessException(String message) {
        super(message);
    }
}
