package com.example.practicas.mapper;

import com.example.practicas.dto.response.SeguimientoResponse;
import com.example.practicas.entity.Seguimiento;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SeguimientoMapper {
    SeguimientoResponse toResponse(Seguimiento seguimiento);
    Seguimiento toEntity(SeguimientoResponse seguimientoResponse);
}
