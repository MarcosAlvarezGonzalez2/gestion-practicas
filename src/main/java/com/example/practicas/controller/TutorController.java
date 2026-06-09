package com.example.practicas.controller;

import com.example.practicas.dto.request.CrearTutorRequest;
import com.example.practicas.dto.response.TutorResponse;
import com.example.practicas.service.TutorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para la gestión de tutores.
 *
 * <p>Expone endpoints de respuesta HTTP para listar y crear tutores.</p>
 *
 * <p>Endpoints disponibles:</p>
 * <ul>
 *     <li>{@code GET /api/tutores}: Devuelve una lista con todos los tutores.</li>
 *     <li>{@code POST /api/tutores}: Crea un tutor con los parámetros indicados.</li>
 * </ul>
 *
 * <p>Delega la lógica de negocio en {@link TutorService}.</p>
 *
 * @see TutorService
 * @author
 * @since 1.0
 */
@RestController
@RequestMapping("/api/tutores")
@RequiredArgsConstructor
public class TutorController {
    private final TutorService tutorService;
    /**
     * Lista todos los tutores registrados.
     *
     * @return {@link ResponseEntity} con la lista de {@link TutorResponse} y HTTP 200.
     */
    @Operation(summary = "Obtener tutor")
    @ApiResponse(responseCode = "200",description = "Tutor obtenido correctamente")
    @ApiResponse(responseCode = "400",description = "Datos incorrectos")
    @GetMapping
    public ResponseEntity<List<TutorResponse>> obtenerTutores(){
        List<TutorResponse>tutores=tutorService.listarTutors();
        return ResponseEntity.ok(tutores);
    }
    /**
     * Crea un nuevo tutor con los datos proporcionados.
     *
     * @param crearTutorRequest cuerpo de la petición con los datos del tutor.
     * @return {@link ResponseEntity} con el {@link TutorResponse} creado y HTTP 201.
     */
    @Operation(summary = "Crear tutor")
    @ApiResponse(responseCode = "201",description = "Tutor creado correctamente")
    @ApiResponse(responseCode = "400",description = "Datos incorrectos")
    @PostMapping
    public ResponseEntity<TutorResponse>crearTutor(@Valid @RequestBody CrearTutorRequest crearTutorRequest){
        TutorResponse tutor=tutorService.crearTutores(crearTutorRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(tutor);
    }
}
