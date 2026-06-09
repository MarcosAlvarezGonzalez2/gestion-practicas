package com.example.practicas.repository;

import com.example.practicas.entity.Convenio;
import com.example.practicas.entity.Seguimiento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
/**
 * Repositorio para la gestión de la entidad {@link Seguimiento} en la base de datos.
 *
 * <p>Extiende {@link JpaRepository} proporcionando operaciones CRUD básicas
 * y consultas por ID sobre la tabla {@code Seguimientos}.</p>
 * <p>Incluye consultas personalizadas:</p>
 * <ul>
 *     <li>{@code findByConvenio} : Busca un seguimiento asociado a un convenio concreto.</li>
 * </ul>
 *
 * @see Seguimiento
 * @see Convenio
 * @see JpaRepository
 * @author
 * @since 1.0
 */
public interface SeguimientoRepository extends JpaRepository<Seguimiento, Long> {
    /**
     * Busca un seguimiento asociado al convenio indicado.
     *
     * @param convenio convenio del que se quiere obtener el seguimiento.
     * @return {@link Optional} con el seguimiento encontrado, o vacío si no existe.
     */
    Optional<Seguimiento> findByConvenio(Convenio convenio);
}
