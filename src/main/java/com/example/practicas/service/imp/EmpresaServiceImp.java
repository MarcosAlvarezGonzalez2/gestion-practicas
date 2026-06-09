package com.example.practicas.service.imp;

import com.example.practicas.dto.request.ActualizarEmpresasRequest;
import com.example.practicas.dto.request.CrearEmpresaRequest;
import com.example.practicas.dto.response.EmpresaResponse;
import com.example.practicas.entity.Empresa;
import com.example.practicas.exception.ownexception.BusinessException;
import com.example.practicas.exception.ownexception.ResourceNotFoundException;
import com.example.practicas.mapper.EmpresaMapper;
import com.example.practicas.repository.EmpresaRepository;
import com.example.practicas.service.EmpresaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
/**
 * Implementación del servicio para la gestión de empresas colaboradoras.
 *
 * <p>Proporciona operaciones CRUD sobre la entidad {@link Empresa},
 * utilizando {@link EmpresaMapper} para la conversión entre entidad y DTO.</p>
 *
 * @see EmpresaService
 * @author
 * @since 1.0
 */
@Service
@RequiredArgsConstructor
public class EmpresaServiceImp implements EmpresaService {
    private final EmpresaRepository empresaRepository;
    private final EmpresaMapper empresaMapper;

    /**
     * Obtiene todas las empresas registradas en el sistema.
     *
     * @return Lista de {@link EmpresaResponse} con todas las empresas.
     */
    @Override
    public List<EmpresaResponse> obtenerTodasEmpresas() {
        List<EmpresaResponse> empresas=new ArrayList<>();
        for(Empresa empresa:empresaRepository.findAll()){
            empresas.add(empresaMapper.toResponse(empresa));
        }
        return empresas;
    }

    /**
     * Obtiene una empresa por su identificador.
     *
     * @param id Identificador de la empresa.
     * @return {@link EmpresaResponse} con los datos de la empresa.
     * @throws ResourceNotFoundException si no existe una empresa con el ID proporcionado.
     */
    @Override
    public EmpresaResponse obtenerEmpresa(Long id) {
        Empresa empresa = empresaRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Id de empresa no encontrada"));
        return empresaMapper.toResponse(empresa);
    }

    /**
     * Crea una nueva empresa en el sistema.
     *
     * @param empresa DTO con los datos de la empresa a crear.
     * @return {@link EmpresaResponse} con los datos de la empresa creada.
     */
    @Override
    public EmpresaResponse crearEmpresa(CrearEmpresaRequest empresa) {
        Empresa empresaEntity=empresaRepository.save(empresaMapper.toEntity(empresa));
        return empresaMapper.toResponse(empresaEntity);
    }

    /**
     * Actualiza los campos de una empresa existente. Solo actualiza los campos no nulos.
     *
     * @param empresa DTO con los campos a actualizar.
     * @param id Identificador de la empresa a actualizar.
     * @return {@link EmpresaResponse} con los datos actualizados.
     * @throws BusinessException si el objeto empresa es nulo.
     * @throws ResourceNotFoundException si no existe una empresa con el ID proporcionado.
     */
    @Override
    public EmpresaResponse actualizarEmpresa(ActualizarEmpresasRequest empresa, Long id) {
        if(empresa==null){
            throw new BusinessException("Empresa vacia");
        }
        Empresa empresaEntity=empresaRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Id de empresa no encontrada"));
        if(empresa.getNombre()!=null){
            empresaEntity.setNombre(empresa.getNombre());
        }
        if(empresa.getTelefono()!=null){
            empresaEntity.setTelefono(empresa.getTelefono());
        }
        if(empresa.getPersonaContacto()!=null){
            empresaEntity.setPersonaContacto(empresa.getPersonaContacto());
        }
        if(empresa.getDireccion()!=null){
            empresaEntity.setDireccion(empresa.getDireccion());
        }
        if(empresa.getEmail()!=null){
            empresaEntity.setEmail(empresa.getEmail());
        }
        empresaRepository.save(empresaEntity);
        return empresaMapper.toResponse(empresaEntity);
   }

    /**
     * Elimina una empresa por su identificador.
     *
     * @param id Identificador de la empresa a eliminar.
     * @throws ResourceNotFoundException si no existe una empresa con el ID proporcionado.
     */
    @Override
    public void eliminarEmpresa(Long id) {
        if(!empresaRepository.existsById(id)){
            throw new ResourceNotFoundException("Id de Empresa no encontrada");
        }
        empresaRepository.deleteById(id);
    }
}
