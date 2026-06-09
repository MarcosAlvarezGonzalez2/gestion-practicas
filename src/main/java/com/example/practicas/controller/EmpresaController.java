package com.example.practicas.controller;

import com.example.practicas.dto.request.ActualizarEmpresasRequest;
import com.example.practicas.dto.request.CrearEmpresaRequest;
import com.example.practicas.dto.response.EmpresaResponse;
import com.example.practicas.service.EmpresaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/empresas")
@RequiredArgsConstructor
public class EmpresaController {
    private final EmpresaService empresaService;

    @Operation(summary = "Listar empresas")
    @ApiResponse(responseCode = "200",description = "Listado de empresas correctamente")
    @ApiResponse(responseCode = "400",description = "Datos incorrectos")
    @GetMapping
    public ResponseEntity<List<EmpresaResponse>> listarEmpresas() {
        List<EmpresaResponse>empresas=empresaService.obtenerTodasEmpresas();
        return ResponseEntity.ok(empresas);
    }

    @Operation(summary = "Obtener Empresas")
    @ApiResponse(responseCode = "200",description = "Empresa obtenida correctamente")
    @ApiResponse(responseCode = "400",description = "Datos incorrectos")
    @GetMapping("/{id}")
    public ResponseEntity<EmpresaResponse> obtenerEmpresa(@PathVariable Long id) {
        EmpresaResponse empresa=empresaService.obtenerEmpresa(id);
        return ResponseEntity.ok(empresa);
    }
    @Operation(summary = "Crear empresa")
    @ApiResponse(responseCode = "201",description = "Empresa creada correctamente")
    @ApiResponse(responseCode = "400",description = "Datos incorrectos")
    @PostMapping
    public ResponseEntity<EmpresaResponse> crearEmpresa(@Valid @RequestBody CrearEmpresaRequest crearEmpresaRequest) {
        EmpresaResponse empresa=empresaService.crearEmpresa(crearEmpresaRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(empresa);
    }

    @Operation(summary = "Actualizar empresa")
    @ApiResponse(responseCode = "200",description = "Actualizacion de empresas correctamente")
    @ApiResponse(responseCode = "400",description = "Datos incorrectos")
    @PutMapping("/{id}")
    public ResponseEntity<EmpresaResponse>actualizarEmpresa(@RequestBody ActualizarEmpresasRequest empresa, @PathVariable Long id){
        EmpresaResponse empresaResponse=empresaService.actualizarEmpresa(empresa,id);
        return ResponseEntity.ok(empresaResponse);
    }

    @Operation(summary = "Eliminar empresa")
    @ApiResponse(responseCode = "204", description = "Empresa eliminada correctamente")
    @ApiResponse(responseCode = "404", description = "Empresa no encontrada")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarEmpresa(@PathVariable Long id){
        empresaService.eliminarEmpresa(id);
        return ResponseEntity.noContent().build();
    }
}
