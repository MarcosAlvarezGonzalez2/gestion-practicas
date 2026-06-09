package com.example.practicas.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
/**
 * DTO de respuesta con los datos de un estudiante.
 *
 * <p>Devuelve la información de un estudiante registrado en el sistema.</p>
 *
 * <ul>
 *     <li>{@code id}: Identificador único del estudiante.</li>
 *     <li>{@code nombre}: Nombre del estudiante.</li>
 *     <li>{@code apellido}: Apellido del estudiante.</li>
 *     <li>{@code dni}: DNI identificativo del estudiante.</li>
 *     <li>{@code email}: Correo electrónico del estudiante.</li>
 *     <li>{@code telefono}: Número de teléfono del estudiante.</li>
 *     <li>{@code cicloFormativo}: Ciclo formativo en el que está matriculado.</li>
 *     <li>{@code curso}: Curso académico del estudiante.</li>
 *     <li>{@code fechaAlta}: Fecha de alta del estudiante en el sistema.</li>
 * </ul>
 *
 * @author
 * @since 1.0
 */

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EstudianteResponse {
    private Long id;
    private String nombre;
    private String apellido;
    private String dni;
    private String email;
    private String telefono;
    private String cicloFormativo;
    private String curso;
    private LocalDate fechaAlta;
}
