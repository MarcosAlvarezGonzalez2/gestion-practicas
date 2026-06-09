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

/**
 * Implementación del servicio para la gestión de estudiantes.
 *
 * <p>Proporciona operaciones CRUD sobre la entidad {@link Estudiante},
 * utilizando {@link EstudianteMapper} para la conversión entre entidad y DTO.</p>
 *
 * @see EstudianteService
 * @author
 * @since 1.0
 */
@Service
@RequiredArgsConstructor
public class EstudianteServiceImp implements EstudianteService {
    private final EstudianteRepository estudianteRepository;
    private final EstudianteMapper estudianteMapper;

    /**
     * Obtiene todos los estudiantes registrados en el sistema.
     *
     * @return Lista de {@link EstudianteResponse} con todos los estudiantes.
     */
    @Override
    public List<EstudianteResponse> obtenerTodosEstudiantes() {
        return estudianteRepository.findAll().stream().map(estudianteMapper::toResponse).toList();
    }

    /**
     * Obtiene un estudiante por su identificador.
     *
     * @param id Identificador del estudiante.
     * @return {@link EstudianteResponse} con los datos del estudiante.
     * @throws ResourceNotFoundException si no existe un estudiante con el ID proporcionado.
     */
    @Override
    public EstudianteResponse obtenerEstudiante(Long id) {
        return estudianteMapper.toResponse(estudianteRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Estudiante no encontrado")));
    }

    /**
     * Crea un nuevo estudiante en el sistema.
     *
     * @param estudiante DTO con los datos del estudiante a crear.
     * @return {@link EstudianteResponse} con los datos del estudiante creado.
     * @throws BusinessException si el objeto estudiante es nulo.
     */
    @Override
    public EstudianteResponse crearEstudiante(CrearEstudianteRequest estudiante) {
        if(estudiante==null){
            throw new BusinessException("No existe el estudiante");
        }
        return estudianteMapper.toResponse(estudianteRepository.save(estudianteMapper.toEntity(estudiante)));
    }

    /**
     * Actualiza los campos de un estudiante existente. Solo actualiza los campos no nulos.
     *
     * @param estudiante DTO con los campos a actualizar.
     * @param id Identificador del estudiante a actualizar.
     * @return {@link EstudianteResponse} con los datos actualizados.
     * @throws ResourceNotFoundException si no existe un estudiante con el ID proporcionado.
     */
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

    /**
     * Elimina un estudiante por su identificador.
     *
     * @param id Identificador del estudiante a eliminar.
     * @throws ResourceNotFoundException si no existe un estudiante con el ID proporcionado.
     */
    @Override
    public void eliminarEstudiante(Long id) {
        estudianteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Estudiante no encontrado con id: " + id));
        estudianteRepository.deleteById(id);
    }
}
