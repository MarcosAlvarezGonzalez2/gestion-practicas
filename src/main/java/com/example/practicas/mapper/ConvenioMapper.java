package com.example.practicas.mapper;

import com.example.practicas.dto.request.CrearConvenioRequest;
import com.example.practicas.dto.response.ConvenioResponse;
import com.example.practicas.entity.Convenio;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ConvenioMapper {
    ConvenioResponse toResponse(Convenio convenio);
    Convenio toEntity(ConvenioResponse convenioResponse);

}
