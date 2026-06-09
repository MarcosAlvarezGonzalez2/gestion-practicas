package com.example.practicas.service;

import com.example.practicas.dto.request.CrearSeguimientoRequest;
import com.example.practicas.dto.response.SeguimientoResponse;
import com.example.practicas.service.imp.SeguimientoServiceImp;
import org.springframework.stereotype.Service;
import java.util.*;

/**
 * Contrato del servicio para la gestión de seguimientos de prácticas.
 *
 * @see SeguimientoServiceImp
 * @author
 * @since 1.0
 */
public interface SeguimientoService {

    /**
     * Obtiene todos los seguimientos registrados en el sistema.
     *
     * @return Lista de {@link SeguimientoResponse} con todos los seguimientos.
     */
    List<SeguimientoResponse> listarSeguimientos();

    /**
     * Crea un nuevo registro de seguimiento asociado a un convenio existente.
     *
     * @param seguimiento DTO con los datos del seguimiento a crear.
     * @return {@link SeguimientoResponse} con los datos del seguimiento creado.
     */
    SeguimientoResponse crearSeguimiento(CrearSeguimientoRequest seguimiento);
}
