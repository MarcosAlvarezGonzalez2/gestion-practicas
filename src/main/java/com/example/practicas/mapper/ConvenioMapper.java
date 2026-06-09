package com.example.practicas.mapper;

import com.example.practicas.dto.request.CrearConvenioRequest;
import com.example.practicas.dto.response.ConvenioResponse;
import com.example.practicas.entity.Convenio;
import org.mapstruct.Mapper;
/**
 * Mapper para la conversión entre la entidad {@link Convenio} y sus DTOs.
 *
 * <p>Utiliza MapStruct para generar automáticamente las implementaciones
 * de conversión en tiempo de compilación.</p>
 *
 * <ul>
 *     <li>{@code toResponse}: Convierte una entidad {@link Convenio} a {@link ConvenioResponse}.</li>
 *     <li>{@code toEntity}: Convierte un {@link ConvenioResponse} a entidad {@link Convenio}.</li>
 * </ul>
 *
 * @see Convenio
 * @see ConvenioResponse
 * @author
 * @since 1.0
 */

@Mapper(componentModel = "spring")
public interface ConvenioMapper {
    /**
     * Convierte una entidad {@link Convenio} a su DTO de respuesta.
     *
     * @param convenio entidad a convertir.
     * @return {@link ConvenioResponse} con los datos del convenio.
     */
    ConvenioResponse toResponse(Convenio convenio);

    /**
     * Convierte un DTO de respuesta {@link ConvenioResponse} a entidad {@link Convenio}.
     *
     * @param convenioResponse DTO a convertir.
     * @return entidad {@link Convenio} con los datos del DTO.
     */
    Convenio toEntity(ConvenioResponse convenioResponse);

}
