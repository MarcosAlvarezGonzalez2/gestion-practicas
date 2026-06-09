package com.example.practicas.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;

/**
 * Entidad que representa un usuario del sistema.
 *
 * <p>Mapea la tabla {@code Usuarios} de la base de datos e implementa
 * {@link UserDetails} para integrarse con Spring Security.</p>
 *
 * <ul>
 *     <li>{@code id}: Identificador único del usuario.</li>
 *     <li>{@code usuario}: Nombre de usuario para autenticación. Único.</li>
 *     <li>{@code password}: Contraseña cifrada del usuario.</li>
 *     <li>{@code email}: Correo electrónico del usuario.</li>
 *     <li>{@code role}: Rol del usuario en el sistema {@link Rol}.</li>
 *     <li>{@code activo}: Indica si el usuario está habilitado en el sistema.</li>
 *     <li>{@code fechaCreacion}: Fecha de creación de la cuenta.</li>
 * </ul>
 *
 * @see Rol
 * @see UserDetails
 * @author
 * @since 1.0
 */
@Entity
@Table(name = "Usuarios")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Usuario implements UserDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(unique = true, nullable = false,name = "id_usuario")
    private Long id;
    @Column(name = "usuario",unique = true)
    private String usuario;
    @Column(name = "contraseña")
    private String password;
    @Column(name = "correo")
    private String email;
    @Enumerated(EnumType.STRING)
    @Column(name = "rol")
    private Rol role;
    @Column(name = "activo")
    private boolean activo;
    @Column(name = "fecha_creacion")
    private LocalDate fechaCreacion;

    /**
     * Devuelve los roles del usuario como autoridades de Spring Security.
     *
     * @return colección con la autoridad correspondiente al rol del usuario.
     */
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority(role.name()));
    }
    /**
     * Devuelve el nombre de usuario utilizado para la autenticación.
     *
     * @return nombre de usuario.
     */
    @Override
    public String getUsername() {
        return getUsuario();
    }
    /**
     * Indica si la cuenta no está bloqueada.
     * Por defecto siempre devuelve {@code true}.
     *
     * @return {@code true} si la cuenta está activa y no bloqueada.
     */
    @Override
    public boolean isAccountNonLocked() {
        return UserDetails.super.isAccountNonLocked();
    }
    /**
     * Indica si las credenciales no han expirado.
     * Por defecto siempre devuelve {@code true}.
     *
     * @return {@code true} si las credenciales están vigentes.
     */
    @Override
    public boolean isCredentialsNonExpired() {
        return UserDetails.super.isCredentialsNonExpired();
    }
    /**
     * Indica si el usuario está habilitado en el sistema.
     *
     * @return {@code true} si el campo {@code activo} es {@code true}.
     */
    @Override
    public boolean isEnabled() {
        return activo;
    }
}
