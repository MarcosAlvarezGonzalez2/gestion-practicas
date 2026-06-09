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

@RestController
@RequestMapping("/api/tutores")
@RequiredArgsConstructor
public class TutorController {
    private final TutorService tutorService;
    @Operation(summary = "Obtener tutor")
    @ApiResponse(responseCode = "200",description = "Tutor obtenido correctamente")
    @ApiResponse(responseCode = "400",description = "Datos incorrectos")
    @GetMapping
    public ResponseEntity<List<TutorResponse>> obtenerTutores(){
        List<TutorResponse>tutores=tutorService.listarTutors();
        return ResponseEntity.ok(tutores);
    }
    @Operation(summary = "Crear tutor")
    @ApiResponse(responseCode = "201",description = "Tutor creado correctamente")
    @ApiResponse(responseCode = "400",description = "Datos incorrectos")
    @PostMapping
    public ResponseEntity<TutorResponse>crearTutor(@Valid @RequestBody CrearTutorRequest crearTutorRequest){
        TutorResponse tutor=tutorService.crearTutores(crearTutorRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(tutor);
    }
}
