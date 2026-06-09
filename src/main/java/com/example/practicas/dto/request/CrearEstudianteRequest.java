package com.example.practicas.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CrearEstudianteRequest {
    @NotBlank(message = "EL NOMBRE NO TIENE QUE ESTAR VACIO")
    private String nombre;
    @NotBlank(message = "EL APELLIDO NO TIENE QUE ESTAR VACIO")
    private String apellido;
    @NotBlank(message = "EL DNI NO TIENE QUE ESTAR VACIO")
    private String dni;
    @NotBlank(message = "EL CORREO NO TIENE QUE ESTAR VACIO")
    @Email(message = "Tiene que ser un email")
    private String email;
    private String telefono;
    private String cicloFormativo;
    private String curso;
    private LocalDate fechaAlta;

}
