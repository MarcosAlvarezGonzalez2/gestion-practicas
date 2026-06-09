package com.example.practicas.service;
import com.example.practicas.dto.request.ActualizarConvenioRequest;
import com.example.practicas.dto.request.CrearConvenioRequest;
import com.example.practicas.dto.response.ConvenioResponse;
import com.example.practicas.service.imp.ConvenioServiceImp;
import org.springframework.stereotype.Service;

import java.util.List;
/**
 * Contrato del servicio para la gestión de convenios de prácticas.
 *
 * @see ConvenioServiceImp
 * @author
 * @since 1.0
 */
public interface ConvenioService {

    /**
     * Obtiene todos los convenios registrados en el sistema.
     *
     * @return Lista de {@link ConvenioResponse} con todos los convenios.
     */
    List<ConvenioResponse> listarConvenios();

    /**
     * Crea un nuevo convenio vinculando empresa, estudiante y tutores.
     *
     * @param convenio DTO con los IDs de las entidades relacionadas y fechas del convenio.
     * @return {@link ConvenioResponse} con los datos del convenio creado.
     */
    ConvenioResponse crearConvenio(CrearConvenioRequest convenio);

    /**
     * Actualiza los campos de un convenio existente.
     *
     * @param convenio DTO con los campos a actualizar.
     * @param id Identificador del convenio a actualizar.
     * @return {@link ConvenioResponse} con los datos actualizados.
     */
    ConvenioResponse actualizarConvenio(ActualizarConvenioRequest convenio, Long id);
}