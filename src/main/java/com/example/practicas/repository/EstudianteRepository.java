package com.example.practicas.repository;

import com.example.practicas.entity.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;
/**
 * Repositorio para la gestión de la entidad {@link Estudiante} en la base de datos.
 *
 * <p>Extiende {@link JpaRepository} proporcionando operaciones CRUD básicas
 * y consultas por ID sobre la tabla {@code Estudiantes}.</p>
 *
 * @see Estudiante
 * @see JpaRepository
 * @author
 * @since 1.0
 */
public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {
}
