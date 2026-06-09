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

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/convenios")
public class ConvenioController {

    private final ConvenioService convenioService;

    @Operation(summary = "Listar todos los convenios")
    @ApiResponse(responseCode = "201",description = "Listado correctamente enviado")
    @ApiResponse(responseCode = "400",description = "Datos incorrectos")
    @GetMapping
    public ResponseEntity<List<ConvenioResponse>> listarConvenios(){
        List<ConvenioResponse>convenios=convenioService.listarConvenios();
        return ResponseEntity.ok(convenios);
    }

    @Operation(summary = "Crear un convenio")
    @ApiResponse(responseCode = "200",description = "Convenio creado correctamente")
    @ApiResponse(responseCode = "400",description = "Datos incorrectos")
    @PostMapping
    public ResponseEntity<ConvenioResponse>crearConvenio(@Valid @RequestBody CrearConvenioRequest crearConvenioRequest){
        ConvenioResponse convenio=convenioService.crearConvenio(crearConvenioRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(convenio);
    }

    @Operation(summary = "Actualizar un convenio")
    @ApiResponse(responseCode = "200",description = "Actualizado correctamente")
    @ApiResponse(responseCode = "400",description = "Datos incorrectos")
    @PutMapping("/{id}")
    public ResponseEntity<ConvenioResponse>actualizarConvenio(@RequestBody ActualizarConvenioRequest convenio,@PathVariable Long id){
        ConvenioResponse convenioActualizado=convenioService.actualizarConvenio(convenio,id);
        return ResponseEntity.status(HttpStatus.OK).body(convenioActualizado);
    }
}
