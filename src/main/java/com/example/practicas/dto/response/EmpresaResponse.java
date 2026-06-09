package com.example.practicas.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmpresaResponse {
    private Long id;
    private String cif;
    private String nombre;
    private String direccion;
    private String email;
    private String telefono;
    private String sector;
}
