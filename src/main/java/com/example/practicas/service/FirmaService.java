package com.example.practicas.service;

import com.example.practicas.service.imp.FirmaServiceImp;

/**
 * Contrato del servicio para la gestión de firmas digitales simuladas.
 *
 * @see FirmaServiceImp
 * @author
 * @since 1.0
 */
public interface FirmaService {

    /**
     * Genera una firma digital simulada para un convenio.
     *
     * @param idConvenio Identificador del convenio a firmar.
     * @return Código UUID generado como firma digital simulada.
     */
    String firmaGenerar(Long idConvenio);
}
