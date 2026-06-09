package com.example.practicas.service;
import com.example.practicas.dto.request.CrearEvaluacionRequest;
import com.example.practicas.dto.response.EvaluacionResponse;
import com.example.practicas.dto.response.SeguimientoResponse;
import com.example.practicas.service.imp.EvaluacionServiceImp;
import org.springframework.stereotype.Service;

import java.util.*;
/**
 * Contrato del servicio para la gestión de evaluaciones de prácticas.
 *
 * @see EvaluacionServiceImp
 * @author
 * @since 1.0
 */
public interface EvaluacionService {

    /**
     * Obtiene todas las evaluaciones registradas en el sistema.
     *
     * @return Lista de {@link EvaluacionResponse} con todas las evaluaciones.
     */
    List<EvaluacionResponse> listarEvaluaciones();

    /**
     * Crea una nueva evaluación asociada a un convenio existente.
     *
     * @param crearEvaluacionRequest DTO con los datos de la evaluación a crear.
     * @return {@link EvaluacionResponse} con los datos de la evaluación creada.
     */
    EvaluacionResponse crearEvaluacion(CrearEvaluacionRequest crearEvaluacionRequest);
}