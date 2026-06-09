package com.example.practicas.dto.request;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ActualizarEstudianteRequest {
    private String email;
    private String telefono;
    private String cicloFormativo;
    private String curso;
}
