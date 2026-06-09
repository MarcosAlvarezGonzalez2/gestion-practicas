package com.example.practicas.dto.request;

import com.example.practicas.entity.Empresa;
import com.example.practicas.entity.Estado;
import com.example.practicas.entity.Estudiante;
import com.example.practicas.entity.Tutor;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
/**
 * DTO de petición para crear un nuevo convenio.
 *
 * <p>Contiene los datos necesarios para registrar un convenio entre un estudiante,
 * una empresa y sus tutores correspondientes.</p>
 *
 * <ul>
 *     <li>{@code empresaID}: ID de la empresa participante en el convenio.</li>
 *     <li>{@code estudianteID}: ID del estudiante asociado al convenio.</li>
 *     <li>{@code tutorAcademicoID}: ID del tutor académico responsable.</li>
 *     <li>{@code tutorEmpresaID}: ID del tutor de empresa responsable.</li>
 *     <li>{@code fechaInicio}: Fecha de inicio del convenio.</li>
 *     <li>{@code fechaFin}: Fecha de fin del convenio.</li>
 *     <li>{@code estado}: Estado inicial del convenio {@link Estado}.</li>
 * </ul>
 *
 * @see Estado
 * @author
 * @since 1.0
 */
@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CrearConvenioRequest {
    @NotNull(message = "El ID de empresa es obligatorio")
    @Positive(message = "El ID de empresa debe ser un valor positivo")
    private Long empresaID;

    @NotNull(message = "El ID de estudiante es obligatorio")
    @Positive(message = "El ID de estudiante debe ser un valor positivo")
    private Long estudianteID;

    @NotNull(message = "El ID de tutor académico es obligatorio")
    @Positive(message = "El ID de tutor académico debe ser un valor positivo")
    private Long tutorAcademicoID;

    @NotNull(message = "El ID de tutor de empresa es obligatorio")
    @Positive(message = "El ID de tutor de empresa debe ser un valor positivo")
    private Long tutorEmpresaID;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private Estado estado;
}
