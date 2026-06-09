package com.example.practicas.repository;

import com.example.practicas.entity.Convenio;
import com.example.practicas.entity.Evaluacion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
/**
 * Repositorio para la gestión de la entidad {@link Evaluacion} en la base de datos.
 *
 * <p>Extiende {@link JpaRepository} proporcionando operaciones CRUD básicas
 * y consultas por ID sobre la tabla {@code evaluaciones}.</p>
 * <p>Incluye consultas personalizadas:</p>
 * <ul>
 *     <li>{@code findByConvenio} : Busca una evaluación asociada a un convenio concreto.</li>
 * </ul>
 *
 * @see Evaluacion
 * @see Convenio
 * @see JpaRepository
 * @author
 * @since 1.0
 */
public interface EvaluacionRepository extends JpaRepository<Evaluacion, Long> {
    /**
     * Busca una evaluación asociada al convenio indicado.
     *
     * @param convenio convenio del que se quiere obtener la evaluación.
     * @return {@link Optional} con la evaluación encontrada, o vacío si no existe.
     */
    Optional<Evaluacion> findByConvenio(Convenio convenio);
}
