package com.example.practicas.service;

import com.example.practicas.dto.request.ActualizarEmpresasRequest;
import com.example.practicas.dto.request.CrearEmpresaRequest;
import com.example.practicas.dto.response.EmpresaResponse;
import com.example.practicas.entity.Empresa;

import java.util.*;

public interface EmpresaService {
    List<EmpresaResponse>obtenerTodasEmpresas();
    EmpresaResponse obtenerEmpresa(Long id);
    EmpresaResponse crearEmpresa(CrearEmpresaRequest empresa);
    EmpresaResponse actualizarEmpresa(ActualizarEmpresasRequest empresa, Long id);
    void  eliminarEmpresa(Long id);
}
