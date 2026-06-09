package com.example.practicas.controller;

import com.example.practicas.dto.request.ActualizarConvenioRequest;
import com.example.practicas.dto.request.CrearConvenioRequest;
import com.example.practicas.dto.response.ConvenioResponse;
import com.example.practicas.service.ConvenioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador REST para la gestión de convenios.
 *
 * <p>Expone los endpoints HTTP para crear, listar y actualizar convenios.</p>
 * <p>Endpoints disponibles:</p>
 * <ul>
 *     <li>{@code GET  /api/convenios}: Devuelve la lista de todos los convenios.</li>
 *     <li>{@code POST /api/convenios}: Crea un nuevo convenio y lo devuelve.</li>
 *     <li>{@code PUT  /api/convenios/{id}}: Actualiza el convenio identificado por su ID.</li>
 * </ul>
 * <p>Delega la lógica de negocio en {@link ConvenioService}.</p>
 *
 * @see ConvenioService
 * @author
 * @since 1.0
 */

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/convenios")
public class ConvenioController {

    private final ConvenioService convenioService;

    /**
     * Lista todos los convenios registrados.
     *
     * @return {@link ResponseEntity} con la lista de {@link ConvenioResponse} y HTTP 200.
     */
    @Operation(summary = "Listar todos los convenios")
    @ApiResponse(responseCode = "201",description = "Listado correctamente enviado")
    @ApiResponse(responseCode = "400",description = "Datos incorrectos")
    @GetMapping
    public ResponseEntity<List<ConvenioResponse>> listarConvenios(){
        List<ConvenioResponse>convenios=convenioService.listarConvenios();
        return ResponseEntity.ok(convenios);
    }
    /**
     * Crea un nuevo convenio a partir de los datos proporcionados.
     *
     * @param crearConvenioRequest cuerpo de la petición con los datos del convenio.
     * @return {@link ResponseEntity} con el {@link ConvenioResponse} creado y HTTP 201.
     */
    @Operation(summary = "Crear un convenio")
    @ApiResponse(responseCode = "200",description = "Convenio creado correctamente")
    @ApiResponse(responseCode = "400",description = "Datos incorrectos")
    @PostMapping
    public ResponseEntity<ConvenioResponse>crearConvenio(@Valid @RequestBody CrearConvenioRequest crearConvenioRequest){
        ConvenioResponse convenio=convenioService.crearConvenio(crearConvenioRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(convenio);
    }
    /**
     * Actualiza los datos de un convenio existente.
     *
     * @param convenio cuerpo de la petición con los nuevos datos del convenio.
     * @param id       identificador del convenio a actualizar.
     * @return {@link ResponseEntity} con el {@link ConvenioResponse} actualizado y HTTP 200.
     */
    @Operation(summary = "Actualizar un convenio")
    @ApiResponse(responseCode = "200",description = "Actualizado correctamente")
    @ApiResponse(responseCode = "400",description = "Datos incorrectos")
    @PutMapping("/{id}")
    public ResponseEntity<ConvenioResponse>actualizarConvenio(@RequestBody ActualizarConvenioRequest convenio,@PathVariable Long id){
        ConvenioResponse convenioActualizado=convenioService.actualizarConvenio(convenio,id);
        return ResponseEntity.status(HttpStatus.OK).body(convenioActualizado);
    }
}
