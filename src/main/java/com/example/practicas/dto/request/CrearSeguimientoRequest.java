package com.example.practicas.dto.request;

import com.example.practicas.entity.Convenio;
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
public class CrearSeguimientoRequest {
    @NotNull(message = "EL CONVENIO NO TIENE QUE ESTAR NULO")
    @Positive(message = "EL ID TIENE QUE SER POSITIVO")
    private Long convenioID;
    @NotNull(message = "LA FECHA NO TIENE QUE ESTAR NULO")
    private LocalDate fecha;
    @NotBlank(message = "LA DESCRIPCIÓN NO TIENE QUE ESTAR VACIA")
    private String descripcion;
    @NotNull(message = "LAS HORAS REALIZADAS NO TIENE QUE ESTAR NULO")
    @Positive(message = "LAS HORAS TIENE QUE SER POSITIVO")
    private Integer horasRealizadas;
    private String observaciones;
}
