package com.example.practicas.mapper;

import com.example.practicas.dto.request.CrearEstudianteRequest;
import com.example.practicas.dto.response.EstudianteResponse;
import com.example.practicas.entity.Estudiante;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EstudianteMapper {
    EstudianteResponse toResponse(Estudiante estudiante);
    Estudiante toEntity(EstudianteResponse estudianteResponse);
    Estudiante toEntity(CrearEstudianteRequest crearEstudianteRequest);
}
