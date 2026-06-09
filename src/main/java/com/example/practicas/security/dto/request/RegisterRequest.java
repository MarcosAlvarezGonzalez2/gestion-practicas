package com.example.practicas.security.dto.request;


import com.example.practicas.entity.Rol;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class RegisterRequest {
    private String usuario;
    private String password;
    private String email;
    private Rol role;
}
