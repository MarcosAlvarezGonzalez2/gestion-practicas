package com.example.practicas.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
/**
 * Entidad que representa la evaluación de un convenio de prácticas.
 *
 * <p>Mapea la tabla {@code evaluaciones} de la base de datos y almacena
 * las notas y observaciones del período de prácticas de un estudiante.</p>
 *
 * <ul>
 *     <li>{@code id}: Identificador único de la evaluación.</li>
 *     <li>{@code convenio}: Convenio asociado a la evaluación.</li>
 *     <li>{@code notaTecnica}: Nota técnica del estudiante, entre 0 y 10.</li>
 *     <li>{@code notaActitud}: Nota de actitud del estudiante, entre 0 y 10.</li>
 *     <li>{@code notaAsistencia}: Nota de asistencia del estudiante, entre 0 y 10.</li>
 *     <li>{@code comentarios}: Comentarios adicionales sobre la evaluación.</li>
 *     <li>{@code fecha}: Fecha en la que se realizó la evaluación.</li>
 * </ul>
 *
 * @see Convenio
 * @author
 * @since 1.0
 */

@Entity
@Table(name = "evaluaciones")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Evaluacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_convenio")
    private Convenio convenio;

    @Column(name = "nota_tecnica")
    private Double notaTecnica;

    @Column(name = "nota_actitud")
    private Integer notaActitud;

    @Column(name = "nota_asistencia")
    private Integer notaAsistencia;

    @Column(name = "comentarios")
    private String comentarios;

    @Column(name = "fecha")
    private LocalDate fecha;
}
