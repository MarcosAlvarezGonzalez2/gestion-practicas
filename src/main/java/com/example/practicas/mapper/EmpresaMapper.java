package com.example.practicas.mapper;

import com.example.practicas.dto.request.CrearEmpresaRequest;
import com.example.practicas.dto.response.EmpresaResponse;
import com.example.practicas.entity.Empresa;
import org.mapstruct.Mapper;
/**
 * Mapper para la conversión entre la entidad {@link Empresa} y sus DTOs.
 *
 * <p>Utiliza MapStruct para generar automáticamente las implementaciones
 * de conversión en tiempo de compilación.</p>
 *
 * <ul>
 *     <li>{@code toResponse}              : Convierte una entidad {@link Empresa} a {@link EmpresaResponse}.</li>
 *     <li>{@code toEntity(EmpresaResponse)}: Convierte un {@link EmpresaResponse} a entidad {@link Empresa}.</li>
 *     <li>{@code toEntity(CrearEmpresaRequest)}: Convierte un {@link CrearEmpresaRequest} a entidad {@link Empresa}.</li>
 * </ul>
 *
 * @see Empresa
 * @see EmpresaResponse
 * @see CrearEmpresaRequest
 * @author
 * @since 1.0
 */
@Mapper(componentModel = "spring")
public interface EmpresaMapper {
    /**
     * Convierte una entidad {@link Empresa} a su DTO de respuesta.
     *
     * @param empresa entidad a convertir.
     * @return {@link EmpresaResponse} con los datos de la empresa.
     */
    EmpresaResponse toResponse(Empresa empresa);

    /**
     * Convierte un DTO de respuesta {@link EmpresaResponse} a entidad {@link Empresa}.
     *
     * @param empresaResponse DTO a convertir.
     * @return entidad {@link Empresa} con los datos del DTO.
     */
    Empresa toEntity(EmpresaResponse empresaResponse);
    /**
     * Convierte un DTO de creación {@link CrearEmpresaRequest} a entidad {@link Empresa}.
     *
     * @param empresa DTO de creación a convertir.
     * @return entidad {@link Empresa} con los datos del DTO.
     */
    Empresa toEntity(CrearEmpresaRequest empresa);
}
