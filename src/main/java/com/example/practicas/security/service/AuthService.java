package com.example.practicas.security.service;

import com.example.practicas.entity.Rol;
import com.example.practicas.entity.Usuario;
import com.example.practicas.repository.UsuarioRepository;
import com.example.practicas.security.dto.request.LoginRequest;
import com.example.practicas.security.dto.request.RegisterRequest;
import com.example.practicas.security.dto.response.AuthResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UsuarioRepository usuarioRepository;
    private final UserDetailsService userDetailsService;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;

    public AuthResponse login(LoginRequest loginRequest) {
        Usuario user= (Usuario) userDetailsService.loadUserByUsername(loginRequest.getUsuario());
        if(!passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())) {
            throw new BadCredentialsException("Contraseña incorrecta");
        }
        return AuthResponse.builder().token(jwtService.generateToken(user)).build();
    }
    public AuthResponse register(RegisterRequest request) {
        Usuario user=Usuario.builder()
                .email(request.getEmail())
                .role(Rol.valueOf(String.valueOf(request.getRole())))
                .password(passwordEncoder.encode(request.getPassword()))
                .usuario(request.getUsuario())
                .activo(true)
                .fechaCreacion(LocalDate.now())
                .build();
        usuarioRepository.save(user);
        return AuthResponse.builder().token(jwtService.generateToken(user)).build();
    }

}
