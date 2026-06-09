package com.example.practicas.controller;

import com.example.practicas.dto.request.CrearEvaluacionRequest;
import com.example.practicas.dto.response.EvaluacionResponse;
import com.example.practicas.service.EvaluacionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/evaluaciones")
@RequiredArgsConstructor
public class EvaluacionController {
    private final EvaluacionService evaluacionService;


    @Operation(summary = "Listar evaluaciones")
    @ApiResponse(responseCode = "200",description = "Listado correctamente")
    @ApiResponse(responseCode = "400",description = "Datos incorrectos")
    @GetMapping
    public ResponseEntity<List<EvaluacionResponse>>listarEvaluaciones(){
        List<EvaluacionResponse> listaEvaluaciones = evaluacionService.listarEvaluaciones();
        return ResponseEntity.ok(listaEvaluaciones);
    }

    @Operation(summary = "Crear evaluaciones")
    @ApiResponse(responseCode = "201",description = "Evaluacion creada correctamente")
    @ApiResponse(responseCode = "400",description = "Datos incorrectos")
    @PostMapping
    public ResponseEntity<EvaluacionResponse>crearEvaluacion(@Valid @RequestBody CrearEvaluacionRequest crearEvaluacionRequest){
        EvaluacionResponse evaluacion=evaluacionService.crearEvaluacion(crearEvaluacionRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(evaluacion);
    }
}
