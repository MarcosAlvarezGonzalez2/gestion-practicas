package com.example.practicas.service.imp;

import com.example.practicas.dto.request.CrearTutorRequest;
import com.example.practicas.dto.response.TutorResponse;
import com.example.practicas.entity.Tutor;
import com.example.practicas.mapper.TutorMapper;
import com.example.practicas.repository.TutorRepository;
import com.example.practicas.service.TutorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Implementación del servicio para la gestión de tutores.
 *
 * <p>Gestiona la creación y consulta de tutores, tanto académicos
 * como de empresa, utilizando {@link TutorMapper} para la conversión.</p>
 *
 * @see TutorService
 * @author
 * @since 1.0
 */
@Service
@RequiredArgsConstructor
public class TutorServiceImp implements TutorService {
    private final TutorRepository tutorRepository;
    private final TutorMapper tutorMapper;

    /**
     * Obtiene todos los tutores registrados en el sistema.
     *
     * @return Lista de {@link TutorResponse} con todos los tutores.
     */
    @Override
    public List<TutorResponse> listarTutors() {
        return tutorRepository.findAll().stream().map(tutorMapper::toResponse).toList();
    }

    /**
     * Crea un nuevo tutor en el sistema.
     *
     * @param tutor DTO con los datos del tutor a crear.
     * @return {@link TutorResponse} con los datos del tutor creado.
     */
    @Override
    public TutorResponse crearTutores(CrearTutorRequest tutor) {
        return tutorMapper.toResponse(tutorRepository.save(tutorMapper.toEntity(tutor)));
    }
}
