package com.example.practicas.mapper;

import com.example.practicas.dto.response.EvaluacionResponse;
import com.example.practicas.entity.Evaluacion;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EvaluacionMapper {
    EvaluacionResponse toResponse(Evaluacion evaluacion);
    Evaluacion toEntity(EvaluacionResponse evaluacionResponse);
}
