package com.example.practicas.repository;

import com.example.practicas.entity.Convenio;
import org.springframework.data.jpa.repository.JpaRepository;
/**
 * Repositorio para la gestión de la entidad {@link Convenio} en la base de datos.
 *
 * <p>Extiende {@link JpaRepository} proporcionando operaciones CRUD básicas
 * y consultas por ID sobre la tabla {@code Convenios}.</p>
 *
 * @see Convenio
 * @see JpaRepository
 * @author
 * @since 1.0
 */
public interface ConvenioRepository extends JpaRepository<Convenio, Long> {
}
