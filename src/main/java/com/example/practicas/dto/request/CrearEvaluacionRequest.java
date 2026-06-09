package com.example.practicas.dto.request;

import com.example.practicas.entity.Convenio;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CrearEvaluacionRequest {
    @NotNull(message = "EL ID DEL CONVENIO NO TIENE QUE ESTAR VACIO")
    @Positive(message = "EL ID TIENE QUE SER POSITIVO")
    private Long convenioID;
    @NotNull(message = "LA NOTA TÉCNICA NO TIENE QUE ESTAR NULO")
    @Positive(message = "LA NOTA TIENE QUE SER POSITIVA")
    @Size(max = 10,min = 0,message = "MAXIMO UN 10 MINIMO UN 0")
    private Double notaTecnica;
    @Positive(message = "LA NOTA TIENE QUE SER POSITIVA")
    @Size(max = 10,min = 0,message = "MAXIMO UN 10 MINIMO UN 0")
    private Integer notaActitud;
    @Positive(message = "LA NOTA TIENE QUE SER POSITIVA")
    @Size(max = 10,min = 0,message = "MAXIMO UN 10 MINIMO UN 0")
    private Integer notaAsistencia;
    private String comentarios;
    private LocalDate fecha;
}
