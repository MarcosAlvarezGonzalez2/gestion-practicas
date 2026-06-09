package com.example.practicas.dto.request;

import com.example.practicas.entity.Estado;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ActualizarConvenioRequest {
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private Estado estado;
}
