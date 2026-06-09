package com.example.practicas.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CrearEmpresaRequest {

    @NotBlank(message = "EL NOMBRE NO TIENE QUE ESTAR VACIO")
    private String nombre;
    @NotBlank(message = "EL CIF NO TIENE QUE ESTAR VACIO")
    private String cif;
    @NotBlank(message = "LA DIRECCIÓN NO TIENE QUE ESTAR VACIA")
    private String direccion;
    @NotBlank(message = "EL CORREO NO TIENE QUE ESTAR VACIO")
    @Email(message = "Tiene que ser un email")
    private String email;
    private String telefono;
    private String sector;
    @NotBlank(message = "LA PERSONA DE CONTACTO NO TIENE QUE ESTAR VACIO")
    private String personaContacto;


}
