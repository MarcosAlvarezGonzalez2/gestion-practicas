package com.example.practicas.service;

import com.example.practicas.service.imp.PdfServiceImp;

/**
 * Contrato del servicio para la generación de documentos PDF.
 *
 * @see PdfServiceImp
 * @author
 * @since 1.0
 */
public interface PdfService {

    /**
     * Genera un informe de prácticas en formato PDF para un convenio dado.
     *
     * @param idConvenio Identificador del convenio del que generar el informe.
     * @return Array de bytes con el contenido del PDF generado.
     */
    byte[] informePracticas(Long idConvenio);

    /**
     * Genera un certificado final de prácticas en formato PDF para un convenio dado.
     *
     * @param id Identificador del convenio del que generar el certificado.
     * @return Array de bytes con el contenido del PDF generado.
     */
    byte[] certificadoFinal(Long id);
}