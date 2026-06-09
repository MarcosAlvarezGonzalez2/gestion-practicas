package com.example.practicas.service;

import com.example.practicas.dto.request.ActualizarEstudianteRequest;
import com.example.practicas.dto.request.CrearEstudianteRequest;
import com.example.practicas.dto.response.EstudianteResponse;
import org.springframework.stereotype.Service;

import java.util.List;

public interface EstudianteService {
    List<EstudianteResponse> obtenerTodosEstudiantes();
    EstudianteResponse obtenerEstudiante(Long id);
    EstudianteResponse crearEstudiante(CrearEstudianteRequest estudiante);
    EstudianteResponse actualizarEstudiante(ActualizarEstudianteRequest estudiante, Long id);
    void  eliminarEstudiante(Long id);
}
