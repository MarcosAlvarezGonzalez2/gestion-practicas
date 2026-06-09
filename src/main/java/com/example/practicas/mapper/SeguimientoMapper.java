package com.example.practicas.mapper;

import com.example.practicas.dto.response.SeguimientoResponse;
import com.example.practicas.entity.Seguimiento;
import org.mapstruct.Mapper;
/**
 * Mapper para la conversión entre la entidad {@link Seguimiento} y sus DTOs.
 *
 * <p>Utiliza MapStruct para generar automáticamente las implementaciones
 * de conversión en tiempo de compilación.</p>
 *
 * <ul>
 *     <li>{@code toResponse} : Convierte una entidad {@link Seguimiento} a {@link SeguimientoResponse}.</li>
 *     <li>{@code toEntity}   : Convierte un {@link SeguimientoResponse} a entidad {@link Seguimiento}.</li>
 * </ul>
 *
 * @see Seguimiento
 * @see SeguimientoResponse
 * @author
 * @since 1.0
 */

@Mapper(componentModel = "spring")
public interface SeguimientoMapper {
    /**
     * Convierte una entidad {@link Seguimiento} a su DTO de respuesta.
     *
     * @param seguimiento entidad a convertir.
     * @return {@link SeguimientoResponse} con los datos del seguimiento.
     */
    SeguimientoResponse toResponse(Seguimiento seguimiento);
    /**
     * Convierte un DTO de respuesta {@link SeguimientoResponse} a entidad {@link Seguimiento}.
     *
     * @param seguimientoResponse DTO a convertir.
     * @return entidad {@link Seguimiento} con los datos del DTO.
     */
    Seguimiento toEntity(SeguimientoResponse seguimientoResponse);
}
