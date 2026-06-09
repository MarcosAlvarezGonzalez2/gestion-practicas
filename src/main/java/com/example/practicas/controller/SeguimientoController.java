package com.example.practicas.controller;

import com.example.practicas.dto.request.CrearSeguimientoRequest;
import com.example.practicas.dto.response.SeguimientoResponse;
import com.example.practicas.service.SeguimientoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/seguimientos")
@RequiredArgsConstructor
public class SeguimientoController {
    private final SeguimientoService seguimientoService;
    @GetMapping
    @Operation(summary = "Listar seguimiento")
    @ApiResponse(responseCode = "200",description = "Listado creado correcctamente")
    @ApiResponse(responseCode = "400",description = "Error al mostrar el listado")
    public ResponseEntity<List<SeguimientoResponse>> listarSeguimientos(){
        List<SeguimientoResponse>seguimientos=seguimientoService.listarSeguimientos();
        return ResponseEntity.ok(seguimientos);
    }
    @Operation(summary = "Crear seguimiento")
    @ApiResponse(responseCode = "201",description = "Seguimiento creado correctamente")
    @ApiResponse(responseCode = "400",description = "Datos incorrectos")
    @PostMapping
    public ResponseEntity<SeguimientoResponse>crearSeguimiento(@Valid @RequestBody CrearSeguimientoRequest crearSeguimientoRequest){
        SeguimientoResponse seguimiento=seguimientoService.crearSeguimiento(crearSeguimientoRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(seguimiento);
    }
}
