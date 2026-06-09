package com.example.practicas.controller;

import com.example.practicas.dto.request.CrearEvaluacionRequest;
import com.example.practicas.dto.response.EstudianteResponse;
import com.example.practicas.dto.response.EvaluacionResponse;
import com.example.practicas.service.EmpresaService;
import com.example.practicas.service.EvaluacionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para la gestión de evaluacion.
 *
 * <p>Expone endpoints de respuesta HTTP para listar y crear evaluaciones.</p>
 *
 * <p>Endpoints disponibles:</p>
 * <ul>
 *     <li>{@code GET/api/empresas}: Devuelve una lista con todas las evaluaciones.</li>
 *     <li>{@code POST /api/empresas}: Crea una evaluación con los parámetros indicados.</li>
 * </ul>
 *
 * <p>Delega la lógica de negocio en {@link EvaluacionService}.</p>
 *
 * @see EvaluacionService
 * @author
 * @since 1.0
 */
@RestController
@RequestMapping("/api/evaluaciones")
@RequiredArgsConstructor
public class EvaluacionController {
    private final EvaluacionService evaluacionService;


    /**
     * Lista todos los estudiantes registrados.
     *
     * @return {@link ResponseEntity} con la lista de {@link EstudianteResponse} y HTTP 200.
     */
    @Operation(summary = "Listar evaluaciones")
    @ApiResponse(responseCode = "200",description = "Listado correctamente")
    @ApiResponse(responseCode = "400",description = "Datos incorrectos")
    @GetMapping
    public ResponseEntity<List<EvaluacionResponse>>listarEvaluaciones(){
        List<EvaluacionResponse> listaEvaluaciones = evaluacionService.listarEvaluaciones();
        return ResponseEntity.ok(listaEvaluaciones);
    }


    /**
     * Lista todos los estudiantes registrados.
     *
     * @return {@link ResponseEntity} con la lista de {@link EstudianteResponse} y HTTP 200.
     */
    @Operation(summary = "Crear evaluaciones")
    @ApiResponse(responseCode = "201",description = "Evaluacion creada correctamente")
    @ApiResponse(responseCode = "400",description = "Datos incorrectos")
    @PostMapping
    public ResponseEntity<EvaluacionResponse>crearEvaluacion(@Valid @RequestBody CrearEvaluacionRequest crearEvaluacionRequest){
        EvaluacionResponse evaluacion=evaluacionService.crearEvaluacion(crearEvaluacionRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(evaluacion);
    }
}
