package com.example.practicas.security.config;

import com.example.practicas.security.filter.JwtFilter;
import com.example.practicas.security.service.imp.UserDetailsServiceImp;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
/**
 * Configuración de seguridad de la aplicación.
 *
 * <p>Define la cadena de filtros HTTP, la política de sesiones, el proveedor
 * de autenticación y el manejo de errores de acceso no autorizado.</p>
 *
 * <ul>
 *     <li>Rutas {@code /auth/**} y Swagger accesibles sin autenticación.</li>
 *     <li>Resto de rutas requieren autenticación JWT.</li>
 *     <li>Sesiones sin estado ({@link SessionCreationPolicy#STATELESS}).</li>
 * </ul>
 *
 * @see JwtFilter
 * @see UserDetailsServiceImp
 * @author
 * @since 1.0
 */
@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtFilter jwtFilter;
    private final UserDetailsServiceImp userDetailsService;

    /**
     * Configura la cadena de filtros de seguridad HTTP.
     *
     * @param http objeto de configuración de seguridad HTTP.
     * @return {@link SecurityFilterChain} con la configuración aplicada.
     * @throws Exception si ocurre un error durante la configuración.
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/auth/**").permitAll()
                        .requestMatchers("/swagger-ui/**", "/v3/api-docs/**", "/swagger-ui.html").permitAll()
                        .anyRequest().authenticated()
                )
                .sessionManagement(session -> session
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )
                .exceptionHandling(ex -> ex
                        .authenticationEntryPoint((request, response, authException) -> {
                            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                            response.setContentType("application/json");
                            response.getWriter().write("{\"error\": \"No estás autenticado. Haz login primero\"}");
                        })
                )
                .authenticationProvider(authenticationProvider())
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }

    /**
     * Configura el proveedor de autenticación con el servicio de usuarios y el codificador de contraseñas.
     *
     * @return {@link AuthenticationProvider} configurado con {@link UserDetailsServiceImp} y {@link BCryptPasswordEncoder}.
     */
    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }

    /**
     * Define el codificador de contraseñas usando BCrypt.
     *
     * @return {@link PasswordEncoder} basado en BCrypt.
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * Expone el gestor de autenticación como bean de Spring.
     *
     * @param config configuración de autenticación de Spring Security.
     * @return {@link AuthenticationManager} configurado.
     * @throws Exception si ocurre un error al obtener el gestor de autenticación.
     */
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}