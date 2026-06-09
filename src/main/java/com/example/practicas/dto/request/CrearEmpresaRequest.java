package com.example.practicas.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
/**
 * DTO de petición para crear una nueva empresa.
 *
 * <p>Contiene los datos necesarios para registrar una empresa en el sistema.</p>
 *
 * <ul>
 *     <li>{@code nombre}: Nombre de la empresa. Obligatorio.</li>
 *     <li>{@code cif}: CIF identificativo de la empresa. Obligatorio.</li>
 *     <li>{@code direccion}: Dirección física de la empresa. Obligatoria.</li>
 *     <li>{@code email}: Correo electrónico de contacto. Obligatorio.</li>
 *     <li>{@code telefono}: Número de teléfono de contacto. Opcional.</li>
 *     <li>{@code sector}: Sector al que pertenece la empresa. Opcional.</li>
 *     <li>{@code personaContacto}: Nombre de la persona de contacto. Obligatorio.</li>
 * </ul>
 *
 * @author
 * @since 1.0
 */
@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CrearEmpresaRequest {

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @NotBlank(message = "El CIF es obligatorio")
    private String cif;

    @NotBlank(message = "La dirección es obligatoria")
    private String direccion;

    @NotBlank(message = "El correo electrónico es obligatorio")
    @Email(message = "Debe tener un formato de correo electrónico válido")
    private String email;

    private String telefono;

    private String sector;

    @NotBlank(message = "La persona de contacto es obligatoria")
    private String personaContacto;

}
