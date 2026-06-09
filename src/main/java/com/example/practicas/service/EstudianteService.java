package com.example.practicas.service;

import com.example.practicas.dto.request.ActualizarEstudianteRequest;
import com.example.practicas.dto.request.CrearEstudianteRequest;
import com.example.practicas.dto.response.EstudianteResponse;
import com.example.practicas.service.imp.EstudianteServiceImp;

import java.util.List;

/**
 * Contrato del servicio para la gestión de estudiantes.
 *
 * @see EstudianteServiceImp
 * @author
 * @since 1.0
 */
public interface EstudianteService {

    /**
     * Obtiene todos los estudiantes registrados en el sistema.
     *
     * @return Lista de {@link EstudianteResponse} con todos los estudiantes.
     */
    List<EstudianteResponse> obtenerTodosEstudiantes();

    /**
     * Obtiene un estudiante por su identificador.
     *
     * @param id Identificador del estudiante.
     * @return {@link EstudianteResponse} con los datos del estudiante.
     */
    EstudianteResponse obtenerEstudiante(Long id);

    /**
     * Crea un nuevo estudiante en el sistema.
     *
     * @param estudiante DTO con los datos del estudiante a crear.
     * @return {@link EstudianteResponse} con los datos del estudiante creado.
     */
    EstudianteResponse crearEstudiante(CrearEstudianteRequest estudiante);

    /**
     * Actualiza los campos de un estudiante existente.
     *
     * @param estudiante DTO con los campos a actualizar.
     * @param id Identificador del estudiante a actualizar.
     * @return {@link EstudianteResponse} con los datos actualizados.
     */
    EstudianteResponse actualizarEstudiante(ActualizarEstudianteRequest estudiante, Long id);

    /**
     * Elimina un estudiante por su identificador.
     *
     * @param id Identificador del estudiante a eliminar.
     */
    void eliminarEstudiante(Long id);
}