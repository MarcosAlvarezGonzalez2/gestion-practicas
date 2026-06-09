package com.example.practicas.service;

import com.example.practicas.dto.request.CrearSeguimientoRequest;
import com.example.practicas.dto.response.SeguimientoResponse;
import org.springframework.stereotype.Service;
import java.util.*;

public interface SeguimientoService {
    List<SeguimientoResponse> listarSeguimientos();
    SeguimientoResponse crearSeguimiento(CrearSeguimientoRequest seguimiento);
}
