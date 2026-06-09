package com.example.practicas.controller;

import com.example.practicas.dto.request.ActualizarEmpresasRequest;
import com.example.practicas.dto.request.CrearEmpresaRequest;
import com.example.practicas.dto.response.EmpresaResponse;
import com.example.practicas.service.ConvenioService;
import com.example.practicas.service.EmpresaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para la gestión de empresas.
 *
 * <p>Expone endpoints de respuesta HTTP para listar, obtener, crear, actualizar y eliminar empresas.</p>
 *
 * <p>Endpoints disponibles:</p>
 * <ul>
 *     <li>{@code GET /api/empresas}: Devuelve una lista con todas las empresas.</li>
 *     <li>{@code GET /api/empresas/{id}}: Devuelve una empresa según su ID.</li>
 *     <li>{@code POST /api/empresas}: Crea una empresa con los parámetros indicados.</li>
 *     <li>{@code PUT api/empresas/{id}}: Actualiza una empresa según su ID.</li>
 *     <li>{@code DELETE /api/empresas/{id}}: Elimina una empresa según su ID.</li>
 * </ul>
 *
 * <p>Delega la lógica de negocio en {@link EmpresaService}.</p>
 *
 * @see EmpresaService
 * @author
 * @since 1.0
 */

@RestController
@RequestMapping("/api/empresas")
@RequiredArgsConstructor
public class EmpresaController {
    private final EmpresaService empresaService;

    /**
     * Lista todas las empresas registradas.
     *
     * @return {@link ResponseEntity} con la lista de {@link EmpresaResponse} y HTTP 200.
     */
    @Operation(summary = "Listar empresas")
    @ApiResponse(responseCode = "200",description = "Listado de empresas correctamente")
    @ApiResponse(responseCode = "400",description = "Datos incorrectos")
    @GetMapping
    public ResponseEntity<List<EmpresaResponse>> listarEmpresas() {
        List<EmpresaResponse>empresas=empresaService.obtenerTodasEmpresas();
        return ResponseEntity.ok(empresas);
    }

    /**
     * Obtiene una empresa por su identificador.
     *
     * @param id identificador de la empresa a buscar.
     * @return {@link ResponseEntity} con el {@link EmpresaResponse} encontrado y HTTP 200.
     */
    @Operation(summary = "Obtener Empresas")
    @ApiResponse(responseCode = "200",description = "Empresa obtenida correctamente")
    @ApiResponse(responseCode = "400",description = "Datos incorrectos")
    @GetMapping("/{id}")
    public ResponseEntity<EmpresaResponse> obtenerEmpresa(@PathVariable Long id) {
        EmpresaResponse empresa=empresaService.obtenerEmpresa(id);
        return ResponseEntity.ok(empresa);
    }

    /**
     * Crea una nueva empresa con los datos proporcionados.
     *
     * @param crearEmpresaRequest cuerpo de la petición con los datos de la empresa.
     * @return {@link ResponseEntity} con el {@link EmpresaResponse} creado y HTTP 201.
     */
    @Operation(summary = "Crear empresa")
    @ApiResponse(responseCode = "201",description = "Empresa creada correctamente")
    @ApiResponse(responseCode = "400",description = "Datos incorrectos")
    @PostMapping
    public ResponseEntity<EmpresaResponse> crearEmpresa(@Valid @RequestBody CrearEmpresaRequest crearEmpresaRequest) {
        EmpresaResponse empresa=empresaService.crearEmpresa(crearEmpresaRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(empresa);
    }

    /**
     * Actualiza los datos de una empresa existente.
     *
     * @param empresa cuerpo de la petición con los nuevos datos de la empresa.
     * @param id      identificador de la empresa a actualizar.
     * @return {@link ResponseEntity} con el {@link EmpresaResponse} actualizado y HTTP 200.
     */
    @Operation(summary = "Actualizar empresa")
    @ApiResponse(responseCode = "200",description = "Actualizacion de empresas correctamente")
    @ApiResponse(responseCode = "400",description = "Datos incorrectos")
    @PutMapping("/{id}")
    public ResponseEntity<EmpresaResponse>actualizarEmpresa(@RequestBody ActualizarEmpresasRequest empresa, @PathVariable Long id){
        EmpresaResponse empresaResponse=empresaService.actualizarEmpresa(empresa,id);
        return ResponseEntity.ok(empresaResponse);
    }

    /**
     * Elimina una empresa por su identificador.
     *
     * @param id identificador de la empresa a eliminar.
     * @return {@link ResponseEntity} vacío con HTTP 204.
     */
    @Operation(summary = "Eliminar empresa")
    @ApiResponse(responseCode = "204", description = "Empresa eliminada correctamente")
    @ApiResponse(responseCode = "404", description = "Empresa no encontrada")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarEmpresa(@PathVariable Long id){
        empresaService.eliminarEmpresa(id);
        return ResponseEntity.noContent().build();
    }
}
