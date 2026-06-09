package com.example.practicas.service;

import com.example.practicas.dto.request.CrearEstudianteRequest;
import com.example.practicas.dto.response.EstudianteResponse;
import com.example.practicas.entity.Estudiante;
import com.example.practicas.exception.ownexception.ResourceNotFoundException;
import com.example.practicas.mapper.EstudianteMapper;
import com.example.practicas.repository.EstudianteRepository;
import com.example.practicas.service.imp.EstudianteServiceImp;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.*;

import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class EstudianteServiceTest {
    @Mock
    private EstudianteRepository estudianteRepository;
    @Mock
    private EstudianteMapper estudianteMapper;
    @InjectMocks
    private EstudianteServiceImp estudianteService;

    @Test
    void obtenerTodosEstudiantes(){
        Estudiante estudiante = Estudiante.builder().id(1L).nombre("Marcos").dni("12345").build();
        EstudianteResponse estudianteResponse = EstudianteResponse.builder().id(1L).nombre("Marcos").dni("12345").build();

        when(estudianteRepository.findAll()).thenReturn(List.of(estudiante));
        when(estudianteMapper.toResponse(estudiante)).thenReturn(estudianteResponse);
        List<EstudianteResponse>resultado= estudianteService.obtenerTodosEstudiantes();
        assertThat(resultado).hasSize(1);
        assertThat(resultado.getFirst()).isEqualTo(estudianteResponse);
    }

    @Test
    void obtenerEstudianteCorrecto(){
        Estudiante estudiante = Estudiante.builder().id(1L).nombre("Marcos").dni("12345").build();
        EstudianteResponse estudianteResponse = EstudianteResponse.builder().id(1L).nombre("Marcos").dni("12345").build();
        when(estudianteRepository.findById(1L)).thenReturn(Optional.of(estudiante));
        when(estudianteMapper.toResponse(estudiante)).thenReturn(estudianteResponse);
        assertThat(estudianteService.obtenerEstudiante(1L)).isEqualTo(estudianteResponse);
    }
    @Test
    void obtenerEstudianteInexistente(){
        when(estudianteRepository.findById(1L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class,()->{
            estudianteService.obtenerEstudiante(1L);
        });
    }
    @Test
    void crearEstudiante(){
        CrearEstudianteRequest estudianteRequest=CrearEstudianteRequest.builder().nombre("Marcos").dni("12345").build();
        Estudiante estudiante = Estudiante.builder().id(1L).nombre("Marcos").dni("12345").build();
        EstudianteResponse estudianteResponse = EstudianteResponse.builder().id(1L).nombre("Marcos").dni("12345").build();
        when(estudianteMapper.toEntity(estudianteRequest)).thenReturn(estudiante);
        when(estudianteRepository.save(estudiante)).thenReturn(estudiante);
        when(estudianteMapper.toResponse(estudiante)).thenReturn(estudianteResponse);
        assertThat(estudianteService.crearEstudiante(estudianteRequest)).isEqualTo(estudianteResponse);
    }
}
