package com.example.practicas.repository;

import com.example.practicas.entity.Empresa;
import org.springframework.data.jpa.repository.JpaRepository;
/**
 * Repositorio para la gestión de la entidad {@link Empresa} en la base de datos.
 *
 * <p>Extiende {@link JpaRepository} proporcionando operaciones CRUD básicas
 * y consultas por ID sobre la tabla {@code Empresas}.</p>
 *
 * @see Empresa
 * @see JpaRepository
 * @author
 * @since 1.0
 */
public interface EmpresaRepository extends JpaRepository<Empresa, Long> {
}
