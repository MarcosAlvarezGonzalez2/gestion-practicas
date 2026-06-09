package com.example.practicas.service.imp;

import com.example.practicas.dto.request.CrearSeguimientoRequest;
import com.example.practicas.dto.response.SeguimientoResponse;
import com.example.practicas.entity.Seguimiento;
import com.example.practicas.exception.ownexception.ResourceNotFoundException;
import com.example.practicas.mapper.SeguimientoMapper;
import com.example.practicas.repository.ConvenioRepository;
import com.example.practicas.repository.SeguimientoRepository;
import com.example.practicas.service.SeguimientoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SeguimientoServiceImp implements SeguimientoService {
    private final SeguimientoRepository seguimientoRepository;
    private final SeguimientoMapper seguimientoMapper;
    private final ConvenioRepository convenioRepository;

    @Override
    public List<SeguimientoResponse> listarSeguimientos() {
        return seguimientoRepository.findAll().stream().map(seguimientoMapper::toResponse).toList();
    }

    @Override
    public SeguimientoResponse crearSeguimiento(CrearSeguimientoRequest seguimiento) {
        Seguimiento seguimientoEntity= Seguimiento.builder()
                .convenio(convenioRepository.findById(seguimiento.getConvenioID())
                        .orElseThrow(()->new ResourceNotFoundException("Convenio no encontrado")))
                .fecha(seguimiento.getFecha())
                .descripcion(seguimiento.getDescripcion())
                .horasRealizadas(seguimiento.getHorasRealizadas())
                .observaciones(seguimiento.getObservaciones())
                .build();
        return seguimientoMapper.toResponse(seguimientoRepository.save(seguimientoEntity));
    }
}
