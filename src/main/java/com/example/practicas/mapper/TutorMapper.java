package com.example.practicas.mapper;

import com.example.practicas.dto.request.CrearTutorRequest;
import com.example.practicas.dto.response.TutorResponse;
import com.example.practicas.entity.Tutor;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TutorMapper {
    TutorResponse toResponse(Tutor tutor);
    Tutor toEntity(TutorResponse tutorResponse);
    Tutor toEntity(CrearTutorRequest crearTutorRequest);

}
