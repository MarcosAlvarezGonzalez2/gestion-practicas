package com.example.practicas.exception.ownexception;


/**
 * Excepción para errores producidos durante la generación de documentos PDF.
 *
 * <p>Se lanza cuando ocurre un fallo en el proceso de creación o renderizado
 * de un documento PDF, como plantillas no encontradas o errores de escritura.</p>
 *
 * @see RuntimeException
 * @author
 * @since 1.0
 */
public class PdfGenerationException extends RuntimeException {
    public PdfGenerationException(String message) {
        super(message);
    }
}
