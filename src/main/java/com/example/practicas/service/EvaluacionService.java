package com.example.practicas.service;
import com.example.practicas.dto.request.CrearEvaluacionRequest;
import com.example.practicas.dto.response.EvaluacionResponse;
import com.example.practicas.dto.response.SeguimientoResponse;
import org.springframework.stereotype.Service;

import java.util.*;

public interface EvaluacionService {
    List<EvaluacionResponse> listarEvaluaciones();
    EvaluacionResponse crearEvaluacion(CrearEvaluacionRequest crearEvaluacionRequest);
}
