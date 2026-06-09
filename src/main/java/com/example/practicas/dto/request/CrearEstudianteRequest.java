package com.example.practicas.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
/**
 * DTO de petición para crear un nuevo estudiante.
 *
 * <p>Contiene los datos necesarios para registrar un estudiante en el sistema.</p>
 *
 * <ul>
 *     <li>{@code nombre}: Nombre del estudiante. Obligatorio.</li>
 *     <li>{@code apellido}: Apellido del estudiante. Obligatorio.</li>
 *     <li>{@code dni}: DNI identificativo del estudiante. Obligatorio.</li>
 *     <li>{@code email}: Correo electrónico del estudiante. Obligatorio.</li>
 *     <li>{@code telefono}: Número de teléfono del estudiante. Opcional.</li>
 *     <li>{@code cicloFormativo}: Ciclo formativo en el que está matriculado. Opcional.</li>
 *     <li>{@code curso}: Curso académico del estudiante. Opcional.</li>
 *     <li>{@code fechaAlta}: Fecha de alta del estudiante en el sistema. Opcional.</li>
 * </ul>
 *
 * @author
 * @since 1.0
 */
@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CrearEstudianteRequest {
    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @NotBlank(message = "El apellido es obligatorio")
    private String apellido;

    @NotBlank(message = "El DNI es obligatorio")
    private String dni;

    @NotBlank(message = "El correo electrónico es obligatorio")
    @Email(message = "Debe tener un formato de correo electrónico válido")
    private String email;
    private String telefono;
    private String cicloFormativo;
    private String curso;
    private LocalDate fechaAlta;

}
