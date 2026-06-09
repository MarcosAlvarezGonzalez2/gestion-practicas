package com.example.practicas.repository;

import com.example.practicas.entity.Tutor;
import org.springframework.data.jpa.repository.JpaRepository;
/**
 * Repositorio para la gestión de la entidad {@link Tutor} en la base de datos.
 *
 * <p>Extiende {@link JpaRepository} proporcionando operaciones CRUD básicas
 * y consultas por ID sobre la tabla {@code Tutores}.</p>
 *
 * @see Tutor
 * @see JpaRepository
 * @author
 * @since 1.0
 */
public interface TutorRepository extends JpaRepository<Tutor, Long> {
}
