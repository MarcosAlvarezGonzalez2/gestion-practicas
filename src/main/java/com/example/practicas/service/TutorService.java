package com.example.practicas.service;
import com.example.practicas.dto.request.CrearTutorRequest;
import com.example.practicas.dto.response.TutorResponse;
import org.springframework.stereotype.Service;

import java.util.List;

public interface TutorService {
    List<TutorResponse> listarTutors();
    TutorResponse crearTutores(CrearTutorRequest tutor);
}
