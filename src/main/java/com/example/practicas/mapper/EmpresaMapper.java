package com.example.practicas.mapper;

import com.example.practicas.dto.request.CrearEmpresaRequest;
import com.example.practicas.dto.response.EmpresaResponse;
import com.example.practicas.entity.Empresa;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EmpresaMapper {
    EmpresaResponse toResponse(Empresa empresa);
    Empresa toEntity(EmpresaResponse empresaResponse);
    Empresa toEntity(CrearEmpresaRequest empresa);
}
