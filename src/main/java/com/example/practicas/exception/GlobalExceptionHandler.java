package com.example.practicas.exception;

import com.example.practicas.exception.ownexception.BusinessException;
import com.example.practicas.exception.ownexception.PdfGenerationException;
import com.example.practicas.exception.ownexception.ResourceNotFoundException;
import com.example.practicas.exception.ownexception.UnauthorizedException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.nio.file.AccessDeniedException;

/**
 * Manejador global de excepciones de la aplicación.
 *
 * <p>Centraliza el tratamiento de errores capturando las excepciones lanzadas
 * en cualquier controlador y devolviendo respuestas HTTP adecuadas.</p>
 *
 * <p>Excepciones manejadas:</p>
 * <ul>
 *     <li>{@link ResourceNotFoundException}: HTTP 404 - Recurso no encontrado.</li>
 *     <li>{@link BusinessException}: HTTP 400 - Error de negocio.</li>
 *     <li>{@link UnauthorizedException}: HTTP 401 - Acceso no autorizado.</li>
 *     <li>{@link AccessDeniedException}: HTTP 403 - Sin permisos suficientes.</li>
 *     <li>{@link BadCredentialsException}: HTTP 401 - Credenciales incorrectas.</li>
 *     <li>{@link PdfGenerationException}: HTTP 500 - Error al generar el PDF.</li>
 * </ul>
 *
 * @author
 * @since 1.0
 */

@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Maneja excepciones de recurso no encontrado.
     *
     * @param e excepción capturada con el mensaje del recurso no encontrado.
     * @return {@link ResponseEntity} con el mensaje de error y HTTP 404.
     */
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<String> handleResourceNotFoundException(ResourceNotFoundException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
    }
    /**
     * Maneja excepciones de reglas de negocio.
     *
     * @param e excepción capturada con el mensaje del error de negocio.
     * @return {@link ResponseEntity} con el mensaje de error y HTTP 400.
     */
    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<String> handleBusinessException(BusinessException e) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
    }
    /**
     * Maneja excepciones de acceso no autorizado.
     *
     * @param e excepción capturada con el mensaje del acceso no autorizado.
     * @return {@link ResponseEntity} con el mensaje de error y HTTP 401.
     */
    @ExceptionHandler(UnauthorizedException.class)
    public ResponseEntity<String> handleUnauthorizedException(UnauthorizedException e) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage());
    }
    /**
     * Maneja excepciones de acceso denegado por falta de permisos.
     *
     * @param e excepción capturada al intentar acceder a un recurso sin permisos.
     * @return {@link ResponseEntity} con mensaje genérico y HTTP 403.
     */
    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<String> handleAccessDeniedException(AccessDeniedException e) {
        return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body("No tienes permisos para acceder a este recurso");
    }
    /**
     * Maneja excepciones de credenciales incorrectas.
     *
     * @param e excepción capturada al fallar la autenticación por credenciales inválidas.
     * @return {@link ResponseEntity} con mensaje genérico y HTTP 401.
     */
    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<String> handleBadCredentialsException(BadCredentialsException e) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body("Usuario o contraseña incorrectos");
    }
    /**
     * Maneja excepciones producidas durante la generación de documentos PDF.
     *
     * @param e excepción capturada con el mensaje del error de generación.
     * @return {@link ResponseEntity} con el mensaje de error y HTTP 500.
     */
    @ExceptionHandler(PdfGenerationException.class)
    public ResponseEntity<String> handlePdfGenerationException(PdfGenerationException e) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
    }
}
