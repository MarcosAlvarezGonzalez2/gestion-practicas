package com.example.practicas.dto.request;

import com.example.practicas.entity.Tipo;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CrearTutorRequest {
    @NotBlank(message = "EL NOMBRE NO TIENE QUE ESTAR VACIO")
    private String nombre;
    @NotBlank(message = "EL APELLIDO NO TIENE QUE ESTAR VACIO")
    private String apellido;
    @NotBlank(message = "EL CORREO NO TIENE QUE ESTAR VACIO")
    @Email(message = "Tiene que ser un email")
    private String email;
    private String telefono;
    @NotNull(message = "EL TIPO NO PUEDE ESTAR VACIO")
    private Tipo tipo;

}
