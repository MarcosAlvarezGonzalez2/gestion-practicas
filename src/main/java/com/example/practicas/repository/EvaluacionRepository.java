package com.example.practicas.repository;

import com.example.practicas.entity.Convenio;
import com.example.practicas.entity.Evaluacion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EvaluacionRepository extends JpaRepository<Evaluacion, Long> {
    Optional<Evaluacion> findByConvenio(Convenio convenio);
}
