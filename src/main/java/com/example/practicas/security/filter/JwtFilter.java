package com.example.practicas.security.filter;


import com.example.practicas.entity.Usuario;
import com.example.practicas.repository.UsuarioRepository;
import com.example.practicas.security.service.JwtService;
import com.example.practicas.security.service.imp.UserDetailsServiceImp;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

/**
 * Filtro de seguridad para la validación del token JWT en cada petición HTTP.
 *
 * <p>Se ejecuta una sola vez por petición ({@link OncePerRequestFilter}) e intercepta
 * el encabezado {@code Authorization} para extraer y validar el token JWT.
 * Si el token es válido, establece la autenticación en el contexto de seguridad.</p>
 *
 * @see JwtService
 * @see UserDetailsServiceImp
 * @author
 * @since 1.0
 */
@Component
public class JwtFilter extends OncePerRequestFilter {

    @Autowired
    private JwtService jwtService;
    @Autowired
    private UserDetailsServiceImp userDetailsService;

    /**
     * Intercepta cada petición HTTP para validar el token JWT del encabezado {@code Authorization}.
     *
     * @param request petición HTTP entrante.
     * @param response respuesta HTTP saliente.
     * @param filterChain cadena de filtros a continuar tras la validación.
     * @throws ServletException si ocurre un error en el filtro.
     * @throws IOException si ocurre un error de entrada/salida.
     */
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String authHeader=request.getHeader("Authorization");
        if (authHeader==null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request,response);
            return;
        }
        String token =authHeader.substring(7);
        String username = jwtService.extractUsername(token);
        if(username!=null && SecurityContextHolder.getContext().getAuthentication()==null) {
            Usuario usuario= (Usuario) userDetailsService.loadUserByUsername(username);
            if (jwtService.isTokenValid(token, usuario)) {
                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                        usuario,
                        null,
                        usuario.getAuthorities()
                );
                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(authToken);
            }

        }
        filterChain.doFilter(request, response);
}

}
