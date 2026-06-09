package com.example.practicas.repository;

import com.example.practicas.entity.Firma;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FirmaRepository extends JpaRepository<Firma, Long> {
}
