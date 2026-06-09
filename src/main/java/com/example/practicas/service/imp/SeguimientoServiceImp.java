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

/**
 * Implementación del servicio para la gestión de seguimientos de prácticas.
 *
 * <p>Gestiona la creación y consulta de registros de seguimiento asociados
 * a un convenio, incluyendo horas realizadas y observaciones.</p>
 *
 * @see SeguimientoService
 * @author
 * @since 1.0
 */
@Service
@RequiredArgsConstructor
public class SeguimientoServiceImp implements SeguimientoService {
    private final SeguimientoRepository seguimientoRepository;
    private final SeguimientoMapper seguimientoMapper;
    private final ConvenioRepository convenioRepository;

    /**
     * Obtiene todos los seguimientos registrados en el sistema.
     *
     * @return Lista de {@link SeguimientoResponse} con todos los seguimientos.
     */
    @Override
    public List<SeguimientoResponse> listarSeguimientos() {
        return seguimientoRepository.findAll().stream().map(seguimientoMapper::toResponse).toList();
    }

    /**
     * Crea un nuevo registro de seguimiento asociado a un convenio existente.
     *
     * @param seguimiento DTO con los datos del seguimiento a crear.
     * @return {@link SeguimientoResponse} con los datos del seguimiento creado.
     * @throws ResourceNotFoundException si no existe un convenio con el ID proporcionado.
     */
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
