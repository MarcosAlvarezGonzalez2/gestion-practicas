package com.example.practicas.service.imp;

import com.example.practicas.dto.request.ActualizarEstudianteRequest;
import com.example.practicas.dto.request.CrearEstudianteRequest;
import com.example.practicas.dto.response.EstudianteResponse;
import com.example.practicas.entity.Estudiante;
import com.example.practicas.exception.ownexception.BusinessException;
import com.example.practicas.exception.ownexception.ResourceNotFoundException;
import com.example.practicas.mapper.EstudianteMapper;
import com.example.practicas.repository.EstudianteRepository;
import com.example.practicas.service.EstudianteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EstudianteServiceImp implements EstudianteService {
    private final EstudianteRepository estudianteRepository;
    private final EstudianteMapper estudianteMapper;

    @Override
    public List<EstudianteResponse> obtenerTodosEstudiantes() {
        return estudianteRepository.findAll().stream().map(estudianteMapper::toResponse).toList();
    }

    @Override
    public EstudianteResponse obtenerEstudiante(Long id) {
        return estudianteMapper.toResponse(estudianteRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Estudiante no encontrado")));
    }

    @Override
    public EstudianteResponse crearEstudiante(CrearEstudianteRequest estudiante) {
        if(estudiante==null){
            throw new BusinessException("No existe el estudiante");
        }
        return estudianteMapper.toResponse(estudianteRepository.save(estudianteMapper.toEntity(estudiante)));
    }

    @Override
    public EstudianteResponse actualizarEstudiante(ActualizarEstudianteRequest estudiante, Long id) {
        Estudiante estudianteEntity = estudianteRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Estudiante no encontrado"));
        if(estudiante.getEmail()!=null){
            estudianteEntity.setEmail(estudiante.getEmail());
        }
        if(estudiante.getCurso()!=null){
            estudianteEntity.setCurso(estudiante.getCurso());
        }
        if(estudiante.getTelefono()!=null){
            estudianteEntity.setTelefono(estudiante.getTelefono());
        }
        if(estudiante.getCicloFormativo()!=null){
            estudianteEntity.setCicloFormativo(estudiante.getCicloFormativo());
        }
        return estudianteMapper.toResponse(estudianteRepository.save(estudianteEntity));
    }

    @Override
    public void eliminarEstudiante(Long id) {
        estudianteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Estudiante no encontrado con id: " + id));
        estudianteRepository.deleteById(id);
    }
}
