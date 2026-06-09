package com.example.practicas.repository;

import com.example.practicas.entity.Firma;
import org.springframework.data.jpa.repository.JpaRepository;
/**
 * Repositorio para la gestión de la entidad {@link Firma} en la base de datos.
 *
 * <p>Extiende {@link JpaRepository} proporcionando operaciones CRUD básicas
 * y consultas por ID sobre la tabla {@code firmas}.</p>
 *
 * @see Firma
 * @see JpaRepository
 * @author
 * @since 1.0
 */
public interface FirmaRepository extends JpaRepository<Firma, Long> {
}
