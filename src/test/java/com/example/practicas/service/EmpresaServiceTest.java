package com.example.practicas.service;

import com.example.practicas.dto.request.CrearEmpresaRequest;
import com.example.practicas.dto.response.EmpresaResponse;
import com.example.practicas.entity.Empresa;
import com.example.practicas.exception.ownexception.ResourceNotFoundException;
import com.example.practicas.mapper.EmpresaMapper;
import com.example.practicas.repository.EmpresaRepository;
import com.example.practicas.service.imp.EmpresaServiceImp;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.*;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class EmpresaServiceTest {
    @Mock
    private EmpresaRepository empresaRepository;
    @Mock
    private EmpresaMapper  empresaMapper;
    @InjectMocks
    private EmpresaServiceImp empresaService;

    @Test
    void obtenerTodasLasEmpresas(){
        Empresa empresa=Empresa.builder()
                .id(2L)
                .nombre("Nvidia")
                .cif("NvidiaEmpresa")
                .direccion("Calle 1")
                .email("nvidia@nvidia.com")
                .telefono("1231241243")
                .sector("digital")
                .personaContacto("manuel")
                .build();
        EmpresaResponse empresaResponse = EmpresaResponse.builder()
                .id(2L)
                .nombre("Nvidia")
                .build();

        when(empresaRepository.findAll()).thenReturn(List.of(empresa));
        when(empresaMapper.toResponse(empresa)).thenReturn(empresaResponse);

        List<EmpresaResponse>resultad=empresaService.obtenerTodasEmpresas();

        assertThat(resultad).hasSize(1);
        assertThat(resultad.get(0).getNombre()).isEqualTo("Nvidia");
    }
    @Test
    void obtenerEmpresa(){
        Empresa empresa=Empresa.builder()
                .id(2L)
                .nombre("Nvidia")
                .cif("NvidiaEmpresa")
                .direccion("Calle 1")
                .email("nvidia@nvidia.com")
                .telefono("1231241243")
                .sector("digital")
                .personaContacto("manuel")
                .build();
        EmpresaResponse empresaResponse = EmpresaResponse.builder()
                .id(2L)
                .nombre("Nvidia")
                .build();
        when(empresaRepository.findById(2L)).thenReturn(Optional.of(empresa));
        when(empresaMapper.toResponse(empresa)).thenReturn(empresaResponse);
        assertThat(empresaService.obtenerEmpresa(2L)).isEqualTo(empresaResponse);
    }
    @Test
    void obtenerEmpresaInccorreto(){
        when(empresaRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> {
            empresaService.obtenerEmpresa(99L);
        });
    }
    @Test
    void crearEmpresaCorrectamente(){
        CrearEmpresaRequest empresaRequest=CrearEmpresaRequest.builder()
                .nombre("Nvidia")
                .cif("NvidiaEmpresa")
                .direccion("Calle 1")
                .email("nvidia@nvidia.com")
                .telefono("1231241243")
                .sector("digital")
                .personaContacto("manuel")
                .build();
        Empresa empresa=Empresa.builder()
                .id(1L)
                .nombre("Nvidia")
                .cif("NvidiaEmpresa")
                .direccion("Calle 1")
                .email("nvidia@nvidia.com")
                .telefono("1231241243")
                .sector("digital")
                .personaContacto("manuel")
                .build();
        EmpresaResponse empresaResponse = EmpresaResponse.builder()
                .id(2L)
                .nombre("Nvidia")
                .build();
        when(empresaMapper.toEntity(empresaRequest)).thenReturn(empresa);
        when(empresaRepository.save(empresa)).thenReturn(empresa);
        when(empresaMapper.toResponse(empresa)).thenReturn(empresaResponse);

        assertThat(empresaService.crearEmpresa(empresaRequest)).isEqualTo(empresaResponse);
    }
}
