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

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @Operation(summary = "Logear usuario")
    @ApiResponse(responseCode = "200",description = "Usuario logeado correctamente")
    @ApiResponse(responseCode = "400", description = "Datos incorrectos")
        @PostMapping("/login")
            ResponseEntity<AuthResponse>login(@RequestBody LoginRequest loginRequest){
            AuthResponse authResponse=authService.login(loginRequest);
            return ResponseEntity.ok(authResponse);
        }

    @Operation(summary = "Registrar usuario")
    @ApiResponse(responseCode = "201",description = "Usuario registrado correctamente")
    @ApiResponse(responseCode = "400", description = "Datos incorrectos")
        @PostMapping("/register")
            ResponseEntity<AuthResponse>register(@RequestBody RegisterRequest registerRequest){
            AuthResponse authResponse=authService.register(registerRequest);
            return ResponseEntity.ok(authResponse);
        }
}
