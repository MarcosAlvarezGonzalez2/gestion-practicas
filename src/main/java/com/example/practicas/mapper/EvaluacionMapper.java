package com.example.practicas.mapper;

import com.example.practicas.dto.response.EvaluacionResponse;
import com.example.practicas.entity.Evaluacion;
import org.mapstruct.Mapper;

/**
 * Mapper para la conversión entre la entidad {@link Evaluacion} y sus DTOs.
 *
 * <p>Utiliza MapStruct para generar automáticamente las implementaciones
 * de conversión en tiempo de compilación.</p>
 *
 * <ul>
 *     <li>{@code toResponse} : Convierte una entidad {@link Evaluacion} a {@link EvaluacionResponse}.</li>
 *     <li>{@code toEntity}   : Convierte un {@link EvaluacionResponse} a entidad {@link Evaluacion}.</li>
 * </ul>
 *
 * @author
 * @see Evaluacion
 * @see EvaluacionResponse
 * @since 1.0
 */
@Mapper(componentModel = "spring")
public interface EvaluacionMapper {
    /**
     * Convierte una entidad {@link Evaluacion} a su DTO de respuesta.
     *
     * @param evaluacion entidad a convertir.
     * @return {@link EvaluacionResponse} con los datos de la evaluación.
     */
    EvaluacionResponse toResponse(Evaluacion evaluacion);

    /**
     * Convierte un DTO de respuesta {@link EvaluacionResponse} a entidad {@link Evaluacion}.
     *
     * @param evaluacionResponse DTO a convertir.
     * @return entidad {@link Evaluacion} con los datos del DTO.
     */
    Evaluacion toEntity(EvaluacionResponse evaluacionResponse);
}
