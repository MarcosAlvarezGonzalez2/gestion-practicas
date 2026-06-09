package com.example.practicas.service.imp;

import com.example.practicas.dto.request.CrearEvaluacionRequest;
import com.example.practicas.dto.response.EvaluacionResponse;
import com.example.practicas.entity.Evaluacion;
import com.example.practicas.exception.ownexception.ResourceNotFoundException;
import com.example.practicas.mapper.EvaluacionMapper;
import com.example.practicas.repository.ConvenioRepository;
import com.example.practicas.repository.EvaluacionRepository;
import com.example.practicas.service.EvaluacionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EvaluacionServiceImp implements EvaluacionService {
    private final EvaluacionRepository evaluacionRepository;
    private final EvaluacionMapper evaluacionMapper;
    private final ConvenioRepository convenioRepository;

    @Override
    public List<EvaluacionResponse> listarEvaluaciones() {
        return evaluacionRepository.findAll().stream().map(evaluacionMapper::toResponse).toList();
    }

    @Override
    public EvaluacionResponse crearEvaluacion(CrearEvaluacionRequest crearEvaluacionRequest) {
        Evaluacion evaluacion = Evaluacion.builder()
                .convenio(convenioRepository.findById(crearEvaluacionRequest.getConvenioID())
                        .orElseThrow(() -> new ResourceNotFoundException("Convenio no encontrado")))
                .notaTecnica(crearEvaluacionRequest.getNotaTecnica())
                .notaActitud(crearEvaluacionRequest.getNotaActitud())
                .notaAsistencia(crearEvaluacionRequest.getNotaAsistencia())
                .comentarios(crearEvaluacionRequest.getComentarios())
                .fecha(crearEvaluacionRequest.getFecha())
                .build();
        return evaluacionMapper.toResponse(evaluacionRepository.save(evaluacion));
    }
}

