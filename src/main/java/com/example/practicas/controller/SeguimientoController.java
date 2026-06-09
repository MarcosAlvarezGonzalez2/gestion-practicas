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
/**
 * Controlador REST para la gestión de seguimientos.
 *
 * <p>Expone endpoints de respuesta HTTP para listar y crear seguimientos.</p>
 *
 * <p>Endpoints disponibles:</p>
 * <ul>
 *     <li>{@code GET /api/seguimientos}: Devuelve una lista con todos los seguimientos.</li>
 *     <li>{@code POST /api/seguimientos}: Crea un seguimiento con los parámetros indicados.</li>
 * </ul>
 *
 * <p>Delega la lógica de negocio en {@link SeguimientoService}.</p>
 *
 * @see SeguimientoService
 * @author
 * @since 1.0
 */

@RestController
@RequestMapping("/api/seguimientos")
@RequiredArgsConstructor
public class SeguimientoController {
    private final SeguimientoService seguimientoService;
    /**
     * Lista todos los seguimientos registrados.
     *
     * @return {@link ResponseEntity} con la lista de {@link SeguimientoResponse} y HTTP 200.
     */
    @GetMapping
    @Operation(summary = "Listar seguimiento")
    @ApiResponse(responseCode = "200",description = "Listado creado correcctamente")
    @ApiResponse(responseCode = "400",description = "Error al mostrar el listado")
    public ResponseEntity<List<SeguimientoResponse>> listarSeguimientos(){
        List<SeguimientoResponse>seguimientos=seguimientoService.listarSeguimientos();
        return ResponseEntity.ok(seguimientos);
    }
    /**
     * Crea un nuevo seguimiento con los datos proporcionados.
     *
     * @param crearSeguimientoRequest cuerpo de la petición con los datos del seguimiento.
     * @return {@link ResponseEntity} con el {@link SeguimientoResponse} creado y HTTP 201.
     */
    @Operation(summary = "Crear seguimiento")
    @ApiResponse(responseCode = "201",description = "Seguimiento creado correctamente")
    @ApiResponse(responseCode = "400",description = "Datos incorrectos")
    @PostMapping
    public ResponseEntity<SeguimientoResponse>crearSeguimiento(@Valid @RequestBody CrearSeguimientoRequest crearSeguimientoRequest){
        SeguimientoResponse seguimiento=seguimientoService.crearSeguimiento(crearSeguimientoRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(seguimiento);
    }
}
