package com.example.practicas.mapper;

import com.example.practicas.dto.request.CrearEstudianteRequest;
import com.example.practicas.dto.response.EstudianteResponse;
import com.example.practicas.entity.Estudiante;
import org.mapstruct.Mapper;
/**
 * Mapper para la conversión entre la entidad {@link Estudiante} y sus DTOs.
 *
 * <p>Utiliza MapStruct para generar automáticamente las implementaciones
 * de conversión en tiempo de compilación.</p>
 *
 * <ul>
 *     <li>{@code toResponse}                    : Convierte una entidad {@link Estudiante} a {@link EstudianteResponse}.</li>
 *     <li>{@code toEntity(EstudianteResponse)}  : Convierte un {@link EstudianteResponse} a entidad {@link Estudiante}.</li>
 *     <li>{@code toEntity(CrearEstudianteRequest)}: Convierte un {@link CrearEstudianteRequest} a entidad {@link Estudiante}.</li>
 * </ul>
 *
 * @see Estudiante
 * @see EstudianteResponse
 * @see CrearEstudianteRequest
 * @author
 * @since 1.0
 */
@Mapper(componentModel = "spring")
public interface EstudianteMapper {
    /**
     * Convierte una entidad {@link Estudiante} a su DTO de respuesta.
     *
     * @param estudiante entidad a convertir.
     * @return {@link EstudianteResponse} con los datos del estudiante.
     */
    EstudianteResponse toResponse(Estudiante estudiante);
    /**
     * Convierte un DTO de respuesta {@link EstudianteResponse} a entidad {@link Estudiante}.
     *
     * @param estudianteResponse DTO a convertir.
     * @return entidad {@link Estudiante} con los datos del DTO.
     */
    Estudiante toEntity(EstudianteResponse estudianteResponse);
    /**
     * Convierte un DTO de creación {@link CrearEstudianteRequest} a entidad {@link Estudiante}.
     *
     * @param crearEstudianteRequest DTO de creación a convertir.
     * @return entidad {@link Estudiante} con los datos del DTO.
     */
    Estudiante toEntity(CrearEstudianteRequest crearEstudianteRequest);
}
