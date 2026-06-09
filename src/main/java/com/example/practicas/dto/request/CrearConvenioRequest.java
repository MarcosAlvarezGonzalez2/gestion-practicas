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
@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CrearConvenioRequest {
    @NotNull(message = "EL ID DE EMPRESA NO TIENE QUE ESTAR NULO")
    @Positive(message = "EL ID TIENE QUE SER POSITIVO")
    private Long empresaID;
    @NotNull(message = "EL ID DE ESTUDIANTE NO TIENE QUE ESTAR NULO")
    @Positive(message = "EL ID TIENE QUE SER POSITIVO")
    private Long estudianteID;
    @NotNull(message = "EL ID DE TUTOR ACADEMICO NO TIENE QUE ESTAR NULO")
    @Positive(message = "EL ID TIENE QUE SER POSITIVO")
    private Long tutorAcademicoID;
    @NotNull(message = "EL ID DE TUTOR  EMPRESA NO TIENE QUE ESTAR NULO")
    @Positive(message = "EL ID TIENE QUE SER POSITIVO")
    private Long tutorEmpresaID;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private Estado estado;
}
