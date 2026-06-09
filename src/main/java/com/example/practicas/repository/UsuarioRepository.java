package com.example.practicas.repository;

import com.example.practicas.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
/**
 * Repositorio para la gestión de la entidad {@link Usuario} en la base de datos.
 *
 * <p>Extiende {@link JpaRepository} proporcionando operaciones CRUD básicas
 * y consultas por ID sobre la tabla {@code Usuarios}.</p>
 * <p>Incluye consultas personalizadas:</p>
 * <ul>
 *     <li>{@code findByUsuario} : Busca un usuario por su nombre de usuario.</li>
 * </ul>
 *
 * @see Usuario
 * @see JpaRepository
 * @author
 * @since 1.0
 */
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    /**
     * Busca un usuario por su nombre de usuario.
     *
     * @param userName nombre de usuario a buscar.
     * @return {@link Optional} con el usuario encontrado, o vacío si no existe.
     */
    Optional<Usuario> findByUsuario(String userName);
}
