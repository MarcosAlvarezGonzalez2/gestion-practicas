package com.example.practicas.security.controller;

import com.example.practicas.security.dto.request.LoginRequest;
import com.example.practicas.security.dto.request.RegisterRequest;
import com.example.practicas.security.dto.response.AuthResponse;
import com.example.practicas.security.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador REST para la autenticación de usuarios.
 *
 * <p>Expone endpoints públicos para el inicio de sesión y el registro de usuarios.</p>
 *
 * <p>Endpoints disponibles:</p>
 * <ul>
 *     <li>{@code POST /auth/login}: Autentica un usuario y devuelve un token JWT.</li>
 *     <li>{@code POST /auth/register}: Registra un nuevo usuario y devuelve un token JWT.</li>
 * </ul>
 *
 * <p>Delega la lógica de negocio en {@link AuthService}.</p>
 *
 * @see AuthService
 * @author
 * @since 1.0
 */
@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    /**
     * Autentica un usuario con sus credenciales y devuelve un token JWT.
     *
     * @param loginRequest cuerpo de la petición con las credenciales del usuario.
     * @return {@link ResponseEntity} con el {@link AuthResponse} que contiene el token JWT y HTTP 200.
     */
    @Operation(summary = "Logear usuario")
    @ApiResponse(responseCode = "200",description = "Usuario logeado correctamente")
    @ApiResponse(responseCode = "400", description = "Datos incorrectos")
        @PostMapping("/login")
            ResponseEntity<AuthResponse>login(@RequestBody LoginRequest loginRequest){
            AuthResponse authResponse=authService.login(loginRequest);
            return ResponseEntity.ok(authResponse);
        }

    /**
     * Registra un nuevo usuario en el sistema y devuelve un token JWT.
     *
     * @param registerRequest cuerpo de la petición con los datos del nuevo usuario.
     * @return {@link ResponseEntity} con el {@link AuthResponse} que contiene el token JWT y HTTP 200.
     */
    @Operation(summary = "Registrar usuario")
    @ApiResponse(responseCode = "200",description = "Usuario registrado correctamente")
    @ApiResponse(responseCode = "400", description = "Datos incorrectos")
        @PostMapping("/register")
            ResponseEntity<AuthResponse>register(@RequestBody RegisterRequest registerRequest){
            AuthResponse authResponse=authService.register(registerRequest);
            return ResponseEntity.ok(authResponse);
        }
}
