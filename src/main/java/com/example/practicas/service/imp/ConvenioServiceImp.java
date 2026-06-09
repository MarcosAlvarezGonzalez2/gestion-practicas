package com.example.practicas.service.imp;

import com.example.practicas.dto.request.ActualizarConvenioRequest;
import com.example.practicas.dto.request.CrearConvenioRequest;
import com.example.practicas.dto.response.ConvenioResponse;
import com.example.practicas.entity.Convenio;
import com.example.practicas.exception.ownexception.BusinessException;
import com.example.practicas.exception.ownexception.ResourceNotFoundException;
import com.example.practicas.mapper.ConvenioMapper;
import com.example.practicas.repository.ConvenioRepository;
import com.example.practicas.repository.EmpresaRepository;
import com.example.practicas.repository.EstudianteRepository;
import com.example.practicas.repository.TutorRepository;
import com.example.practicas.service.ConvenioService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Implementación del servicio para la gestión de convenios de prácticas.
 *
 * <p>Gestiona las operaciones de creación, actualización y consulta de convenios,
 * resolviendo las relaciones con empresa, estudiante y tutores mediante sus repositorios.</p>
 *
 * @see ConvenioService
 * @author
 * @since 1.0
 */
@Service
@RequiredArgsConstructor
public class ConvenioServiceImp implements ConvenioService {

    private final ConvenioRepository convenioRepository;
    private final ConvenioMapper convenioMapper;
    private final EmpresaRepository empresaRepository;
    private final EstudianteRepository estudianteRepository;
    private final TutorRepository tutorRepository;

    /**
     * Obtiene todos los convenios registrados en el sistema.
     *
     * @return Lista de {@link ConvenioResponse} con todos los convenios.
     */
    @Override
    public List<ConvenioResponse> listarConvenios() {
        return convenioRepository.findAll().stream().map(convenioMapper::toResponse).toList();
    }

    /**
     * Crea un nuevo convenio vinculando empresa, estudiante y tutores.
     *
     * @param convenio DTO con los IDs de las entidades relacionadas y fechas del convenio.
     * @return {@link ConvenioResponse} con los datos del convenio creado.
     * @throws BusinessException si el convenio es nulo o alguna entidad relacionada no existe.
     */
    @Override
    public ConvenioResponse crearConvenio(CrearConvenioRequest convenio) {
        if (convenio == null) {
            throw new BusinessException("Convenio no existente");
        }
        Convenio convenioEntity = Convenio.builder()
                .empresa(empresaRepository.findById(convenio.getEmpresaID())
                        .orElseThrow(() -> new BusinessException("Empresa no existente")))
                .estudiante(estudianteRepository.findById(convenio.getEstudianteID())
                        .orElseThrow(() -> new BusinessException("Estudiante no existente")))
                .tutoresAcademico(tutorRepository.findById(convenio.getTutorAcademicoID())
                        .orElseThrow(() -> new BusinessException("Tutor academico no existente")))
                .tutoresEmpresa(tutorRepository.findById(convenio.getTutorEmpresaID())
                        .orElseThrow(() -> new BusinessException("Tutor empresa no existente")))
                .fechaFin(convenio.getFechaFin())
                .fechaInicio(convenio.getFechaInicio())
                .estado(convenio.getEstado())
                .build();
        return convenioMapper.toResponse(convenioRepository.save(convenioEntity));
    }

    /**
     * Actualiza los campos fecha inicio, fecha fin y estado de un convenio existente.
     *
     * @param convenio DTO con los campos a actualizar.
     * @param id Identificador del convenio a actualizar.
     * @return {@link ConvenioResponse} con los datos actualizados.
     * @throws ResourceNotFoundException si no existe un convenio con el ID proporcionado.
     */
    @Override
    public ConvenioResponse actualizarConvenio(ActualizarConvenioRequest convenio, Long id) {
        Convenio convenioEntity=convenioRepository.findById(id)
                .orElseThrow(() ->  new ResourceNotFoundException("Convenio no encontrado con id: " + id));
        if(convenio.getFechaFin()!=null) {
            convenioEntity.setFechaFin(convenio.getFechaFin());
        }
        if(convenio.getFechaInicio()!=null) {
            convenioEntity.setFechaInicio(convenio.getFechaInicio());
        }
        if(convenio.getEstado()!=null) {
            convenioEntity.setEstado(convenio.getEstado());
        }
        return convenioMapper.toResponse(convenioRepository.save(convenioEntity));
    }
}
