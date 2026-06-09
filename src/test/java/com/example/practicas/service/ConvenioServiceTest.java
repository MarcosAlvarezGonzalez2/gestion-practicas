package com.example.practicas.service;

import com.example.practicas.dto.request.CrearConvenioRequest;
import com.example.practicas.dto.response.ConvenioResponse;
import com.example.practicas.dto.response.EmpresaResponse;
import com.example.practicas.dto.response.EstudianteResponse;
import com.example.practicas.entity.Convenio;
import com.example.practicas.entity.Empresa;
import com.example.practicas.entity.Estudiante;
import com.example.practicas.entity.Tutor;
import com.example.practicas.mapper.ConvenioMapper;
import com.example.practicas.repository.ConvenioRepository;
import com.example.practicas.repository.EmpresaRepository;
import com.example.practicas.repository.EstudianteRepository;
import com.example.practicas.repository.TutorRepository;
import com.example.practicas.service.imp.ConvenioServiceImp;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.*;

import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ConvenioServiceTest {
    @Mock
    private ConvenioRepository convenioRepository;
    @Mock
    private ConvenioMapper convenioMapper;
    @Mock
    private EmpresaRepository empresaRepository;
    @Mock
    private EstudianteRepository estudianteRepository;
    @Mock
    private TutorRepository tutorRepository;
    @InjectMocks
    private ConvenioServiceImp convenioService;

    @Test
    void listarConvenios(){
        Convenio convenio = Convenio.builder().id(1L)
                .estudiante(Estudiante.builder().id(1L).nombre("Marcos").build())
                .empresa(Empresa.builder().id(1L).nombre("Nvidia").build())
                .build();
        ConvenioResponse  convenioResponse = ConvenioResponse.builder().id(1L)
                .estudiante(EstudianteResponse.builder().id(1L).nombre("Marcos").build())
                .empresa(EmpresaResponse.builder().id(1L).nombre("Nvidia").build())
                .build();
        when(convenioRepository.findAll()).thenReturn(List.of(convenio));
        when(convenioMapper.toResponse(convenio)).thenReturn(convenioResponse);
        List<ConvenioResponse> convenios = convenioService.listarConvenios();
        assertThat(convenios).hasSize(1);
    }
    @Test
    void crearConvenio(){
        // Request
        CrearConvenioRequest request = CrearConvenioRequest.builder()
                .empresaID(1L)
                .estudianteID(1L)
                .tutorAcademicoID(1L)
                .tutorEmpresaID(2L)
                .build();

        // Entidades ficticias
        Empresa empresa = Empresa.builder().id(1L).nombre("Nvidia").build();
        Estudiante estudiante = Estudiante.builder().id(1L).nombre("Marcos").build();
        Tutor tutorAcademico = Tutor.builder().id(1L).nombre("Juan").build();
        Tutor tutorEmpresa = Tutor.builder().id(2L).nombre("Maria").build();
        Convenio convenio = Convenio.builder().id(1L).empresa(empresa).estudiante(estudiante).build();

        // Response ficticio
        ConvenioResponse convenioResponse = ConvenioResponse.builder().id(1L)
                .empresa(EmpresaResponse.builder().id(1L).nombre("Nvidia").build())
                .estudiante(EstudianteResponse.builder().id(1L).nombre("Marcos").build())
                .build();

        // Mocks de los repositorios
        when(empresaRepository.findById(1L)).thenReturn(Optional.of(empresa));
        when(estudianteRepository.findById(1L)).thenReturn(Optional.of(estudiante));
        when(tutorRepository.findById(1L)).thenReturn(Optional.of(tutorAcademico));
        when(tutorRepository.findById(2L)).thenReturn(Optional.of(tutorEmpresa));
        when(convenioRepository.save(any(Convenio.class))).thenReturn(convenio);
        when(convenioMapper.toResponse(any(Convenio.class))).thenReturn(convenioResponse);

        // Assert
        assertThat(convenioService.crearConvenio(request)).isEqualTo(convenioResponse);
    }

}
