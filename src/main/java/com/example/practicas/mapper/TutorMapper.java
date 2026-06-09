package com.example.practicas.mapper;

import com.example.practicas.dto.request.CrearTutorRequest;
import com.example.practicas.dto.response.TutorResponse;
import com.example.practicas.entity.Tutor;
import org.mapstruct.Mapper;
/**
 * Mapper para la conversión entre la entidad {@link Tutor} y sus DTOs.
 *
 * <p>Utiliza MapStruct para generar automáticamente las implementaciones
 * de conversión en tiempo de compilación.</p>
 *
 * <ul>
 *     <li>{@code toResponse}                : Convierte una entidad {@link Tutor} a {@link TutorResponse}.</li>
 *     <li>{@code toEntity(TutorResponse)}   : Convierte un {@link TutorResponse} a entidad {@link Tutor}.</li>
 *     <li>{@code toEntity(CrearTutorRequest)}: Convierte un {@link CrearTutorRequest} a entidad {@link Tutor}.</li>
 * </ul>
 *
 * @see Tutor
 * @see TutorResponse
 * @see CrearTutorRequest
 * @author
 * @since 1.0
 */
@Mapper(componentModel = "spring")
public interface TutorMapper {
    /**
     * Convierte una entidad {@link Tutor} a su DTO de respuesta.
     *
     * @param tutor entidad a convertir.
     * @return {@link TutorResponse} con los datos del tutor.
     */
    TutorResponse toResponse(Tutor tutor);
    /**
     * Convierte un DTO de respuesta {@link TutorResponse} a entidad {@link Tutor}.
     *
     * @param tutorResponse DTO a convertir.
     * @return entidad {@link Tutor} con los datos del DTO.
     */
    Tutor toEntity(TutorResponse tutorResponse);
    /**
     * Convierte un DTO de creación {@link CrearTutorRequest} a entidad {@link Tutor}.
     *
     * @param crearTutorRequest DTO de creación a convertir.
     * @return entidad {@link Tutor} con los datos del DTO.
     */
    Tutor toEntity(CrearTutorRequest crearTutorRequest);

}
