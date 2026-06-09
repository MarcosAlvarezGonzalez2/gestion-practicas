package com.example.practicas.controller;

import com.example.practicas.dto.request.ActualizarEstudianteRequest;
import com.example.practicas.dto.request.CrearEstudianteRequest;
import com.example.practicas.dto.response.EstudianteResponse;
import com.example.practicas.service.EstudianteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/estudiantes")
public class EstudianteController {
    private final EstudianteService estudianteService;

    @Operation(summary = "Listar estudiantes")
    @ApiResponse(responseCode = "200", description = "Listado correctamente")
    @ApiResponse(responseCode = "400", description = "Datos incorrectos")
    @GetMapping
    public ResponseEntity<List<EstudianteResponse>> listarEstudiantes(){
        List<EstudianteResponse>estudiantes=estudianteService.obtenerTodosEstudiantes();
        return ResponseEntity.ok(estudiantes);
    }
    @Operation(summary = "Obtener estudiantes")
    @ApiResponse(responseCode = "200", description = "Estudiante obtenido correctamente")
    @ApiResponse(responseCode = "400", description = "Datos incorrectos")
    @GetMapping("/{id}")
    public ResponseEntity<EstudianteResponse>obtenerEstudiantes(@PathVariable Long id){
        EstudianteResponse estudiante=estudianteService.obtenerEstudiante(id);
        return ResponseEntity.ok(estudiante);
    }
    @Operation(summary = "Crear estudiante")
    @ApiResponse(responseCode = "201", description = "Estudiante creado correctamente")
    @ApiResponse(responseCode = "400", description = "Datos incorrectos")
    @PostMapping
    public ResponseEntity<EstudianteResponse>crearEstudiante(@Valid @RequestBody CrearEstudianteRequest crearEstudianteRequest){
        EstudianteResponse estudiante=estudianteService.crearEstudiante(crearEstudianteRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(estudiante);
    }
    @Operation(summary = "Actualizar Estudiante")
    @ApiResponse(responseCode = "200", description = "Estudiante actualizado correctamente")
    @ApiResponse(responseCode = "400", description = "Datos incorrectos")
    @PutMapping("/{id}")
    public ResponseEntity<EstudianteResponse>actualizarEstudiante(@RequestBody ActualizarEstudianteRequest updateEstudianteRequest, @PathVariable Long id){
        EstudianteResponse estudiante=estudianteService.actualizarEstudiante(updateEstudianteRequest,id);
        return ResponseEntity.ok(estudiante);
    }
    @Operation(summary = "Eliminar estudiante")
    @ApiResponse(responseCode = "204", description = "Estudiante eliminado correctamente")
    @ApiResponse(responseCode = "404", description = "Datos incorrectos")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarEstudiante(@PathVariable Long id){
        estudianteService.eliminarEstudiante(id);
        return ResponseEntity.noContent().build();
    }
}
