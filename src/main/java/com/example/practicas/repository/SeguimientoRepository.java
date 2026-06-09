package com.example.practicas.repository;

import com.example.practicas.entity.Convenio;
import com.example.practicas.entity.Seguimiento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SeguimientoRepository extends JpaRepository<Seguimiento, Long> {
    Optional<Seguimiento> findByConvenio(Convenio convenio);
}
