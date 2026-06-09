package com.example.practicas.exception.ownexception;

/**
 * Excepción para recursos no encontrados en el sistema.
 *
 * <p>Se lanza cuando se intenta acceder a un recurso que no existe
 * en la base de datos, como una entidad buscada por un ID inexistente.</p>
 *
 * @see RuntimeException
 * @author
 * @since 1.0
 */
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
