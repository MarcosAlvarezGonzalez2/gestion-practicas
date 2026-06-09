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

@Service
@RequiredArgsConstructor
public class EmpresaServiceImp implements EmpresaService {
    private final EmpresaRepository empresaRepository;
    private final EmpresaMapper empresaMapper;
    @Override
    public List<EmpresaResponse> obtenerTodasEmpresas() {
        List<EmpresaResponse> empresas=new ArrayList<>();
        for(Empresa empresa:empresaRepository.findAll()){
            empresas.add(empresaMapper.toResponse(empresa));
        }
        return empresas;
    }

    @Override
    public EmpresaResponse obtenerEmpresa(Long id) {
        Empresa empresa = empresaRepository.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Id de empresa no encontrada"));
        return empresaMapper.toResponse(empresa);
    }

    @Override
    public EmpresaResponse crearEmpresa(CrearEmpresaRequest empresa) {
        Empresa empresaEntity=empresaRepository.save(empresaMapper.toEntity(empresa));
        return empresaMapper.toResponse(empresaEntity);
    }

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

    @Override
    public void eliminarEmpresa(Long id) {
        if(!empresaRepository.existsById(id)){
            throw new ResourceNotFoundException("Id de Empresa no encontrada");
        }
        empresaRepository.deleteById(id);
    }
}
