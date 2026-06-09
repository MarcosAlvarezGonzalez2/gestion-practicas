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

/**
 * Controlador REST para la gestión de estudiantes.
 *
 * <p>Expone endpoints de respuesta HTTP para listar, obtener, crear, actualizar y eliminar estudiantes.</p>
 *
 * <p>Endpoints disponibles:</p>
 * <ul>
 *     <li>{@code GET /api/estudiantes}: Devuelve una lista con todas los estudiantes.</li>
 *     <li>{@code GET /api/estudiantes/{id}}: Devuelve un estudiante según su ID.</li>
 *     <li>{@code POST /api/estudiantes}: Crea un estudiante con los parámetros indicados.</li>
 *     <li>{@code PUT api/estudiantes/{id}}: Actualiza un estudiante según su ID.</li>
 *     <li>{@code DELETE /api/estudiantes/{id}}: Elimina un estudiante según su ID.</li>
 * </ul>
 *
 * <p>Delega la lógica de negocio en {@link EstudianteService}.</p>
 *
 * @see EstudianteService
 * @author
 * @since 1.0
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/estudiantes")
public class EstudianteController {
    private final EstudianteService estudianteService;

    /**
     * Lista todos los estudiantes registrados.
     *
     * @return {@link ResponseEntity} con la lista de {@link EstudianteResponse} y HTTP 200.
     */
    @Operation(summary = "Listar estudiantes")
    @ApiResponse(responseCode = "200", description = "Listado correctamente")
    @ApiResponse(responseCode = "400", description = "Datos incorrectos")
    @GetMapping
    public ResponseEntity<List<EstudianteResponse>> listarEstudiantes(){
        List<EstudianteResponse>estudiantes=estudianteService.obtenerTodosEstudiantes();
        return ResponseEntity.ok(estudiantes);
    }
    /**
     * Obtiene un estudiante por su identificador.
     *
     * @param id identificador del estudiante a buscar.
     * @return {@link ResponseEntity} con el {@link EstudianteResponse} encontrado y HTTP 200.
     */
    @Operation(summary = "Obtener estudiantes")
    @ApiResponse(responseCode = "200", description = "Estudiante obtenido correctamente")
    @ApiResponse(responseCode = "400", description = "Datos incorrectos")
    @GetMapping("/{id}")
    public ResponseEntity<EstudianteResponse>obtenerEstudiantes(@PathVariable Long id){
        EstudianteResponse estudiante=estudianteService.obtenerEstudiante(id);
        return ResponseEntity.ok(estudiante);
    }
    /**
     * Crea un nuevo estudiante con los datos proporcionados.
     *
     * @param crearEstudianteRequest cuerpo de la petición con los datos del estudiante.
     * @return {@link ResponseEntity} con el {@link EstudianteResponse} creado y HTTP 201.
     */
    @Operation(summary = "Crear estudiante")
    @ApiResponse(responseCode = "201", description = "Estudiante creado correctamente")
    @ApiResponse(responseCode = "400", description = "Datos incorrectos")
    @PostMapping
    public ResponseEntity<EstudianteResponse>crearEstudiante(@Valid @RequestBody CrearEstudianteRequest crearEstudianteRequest){
        EstudianteResponse estudiante=estudianteService.crearEstudiante(crearEstudianteRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(estudiante);
    }
    /**
     * Actualiza los datos de un estudiante existente.
     *
     * @param updateEstudianteRequest cuerpo de la petición con los nuevos datos del estudiante.
     * @param id                      identificador del estudiante a actualizar.
     * @return {@link ResponseEntity} con el {@link EstudianteResponse} actualizado y HTTP 200.
     */
    @Operation(summary = "Actualizar Estudiante")
    @ApiResponse(responseCode = "200", description = "Estudiante actualizado correctamente")
    @ApiResponse(responseCode = "400", description = "Datos incorrectos")
    @PutMapping("/{id}")
    public ResponseEntity<EstudianteResponse>actualizarEstudiante(@RequestBody ActualizarEstudianteRequest updateEstudianteRequest, @PathVariable Long id){
        EstudianteResponse estudiante=estudianteService.actualizarEstudiante(updateEstudianteRequest,id);
        return ResponseEntity.ok(estudiante);
    }
    /**
     * Elimina un estudiante por su identificador.
     *
     * @param id identificador del estudiante a eliminar.
     * @return {@link ResponseEntity} vacío con HTTP 204.
     */
    @Operation(summary = "Eliminar estudiante")
    @ApiResponse(responseCode = "204", description = "Estudiante eliminado correctamente")
    @ApiResponse(responseCode = "404", description = "Datos incorrectos")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarEstudiante(@PathVariable Long id){
        estudianteService.eliminarEstudiante(id);
        return ResponseEntity.noContent().build();
    }
}
