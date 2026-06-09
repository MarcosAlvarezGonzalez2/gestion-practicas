package com.example.practicas.service;
import com.example.practicas.dto.request.CrearTutorRequest;
import com.example.practicas.dto.response.TutorResponse;
import com.example.practicas.service.imp.TutorServiceImp;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Contrato del servicio para la gestión de tutores.
 *
 * @see TutorServiceImp
 * @author
 * @since 1.0
 */
public interface TutorService {

    /**
     * Obtiene todos los tutores registrados en el sistema.
     *
     * @return Lista de {@link TutorResponse} con todos los tutores.
     */
    List<TutorResponse> listarTutors();

    /**
     * Crea un nuevo tutor en el sistema.
     *
     * @param tutor DTO con los datos del tutor a crear.
     * @return {@link TutorResponse} con los datos del tutor creado.
     */
    TutorResponse crearTutores(CrearTutorRequest tutor);
}