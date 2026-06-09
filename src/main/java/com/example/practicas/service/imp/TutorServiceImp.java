package com.example.practicas.service.imp;

import com.example.practicas.dto.request.CrearTutorRequest;
import com.example.practicas.dto.response.TutorResponse;
import com.example.practicas.entity.Tutor;
import com.example.practicas.mapper.TutorMapper;
import com.example.practicas.repository.TutorRepository;
import com.example.practicas.service.TutorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TutorServiceImp implements TutorService {
    private final TutorRepository tutorRepository;
    private final TutorMapper tutorMapper;

    @Override
    public List<TutorResponse> listarTutors() {
        return tutorRepository.findAll().stream().map(tutorMapper::toResponse).toList();
    }

    @Override
    public TutorResponse crearTutores(CrearTutorRequest tutor) {
        return tutorMapper.toResponse(tutorRepository.save(tutorMapper.toEntity(tutor)));
    }
}
