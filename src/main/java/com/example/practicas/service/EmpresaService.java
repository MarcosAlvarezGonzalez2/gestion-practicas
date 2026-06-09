package com.example.practicas.service;

import com.example.practicas.dto.request.ActualizarEmpresasRequest;
import com.example.practicas.dto.request.CrearEmpresaRequest;
import com.example.practicas.dto.response.EmpresaResponse;
import com.example.practicas.entity.Empresa;
import com.example.practicas.service.imp.EmpresaServiceImp;

import java.util.*;
/**
 * Contrato del servicio para la gestión de empresas colaboradoras.
 *
 * @see EmpresaServiceImp
 * @author
 * @since 1.0
 */
public interface EmpresaService {

    /**
     * Obtiene todas las empresas registradas en el sistema.
     *
     * @return Lista de {@link EmpresaResponse} con todas las empresas.
     */
    List<EmpresaResponse> obtenerTodasEmpresas();

    /**
     * Obtiene una empresa por su identificador.
     *
     * @param id Identificador de la empresa.
     * @return {@link EmpresaResponse} con los datos de la empresa.
     */
    EmpresaResponse obtenerEmpresa(Long id);

    /**
     * Crea una nueva empresa en el sistema.
     *
     * @param empresa DTO con los datos de la empresa a crear.
     * @return {@link EmpresaResponse} con los datos de la empresa creada.
     */
    EmpresaResponse crearEmpresa(CrearEmpresaRequest empresa);

    /**
     * Actualiza los campos de una empresa existente.
     *
     * @param empresa DTO con los campos a actualizar.
     * @param id Identificador de la empresa a actualizar.
     * @return {@link EmpresaResponse} con los datos actualizados.
     */
    EmpresaResponse actualizarEmpresa(ActualizarEmpresasRequest empresa, Long id);

    /**
     * Elimina una empresa por su identificador.
     *
     * @param id Identificador de la empresa a eliminar.
     */
    void eliminarEmpresa(Long id);
}