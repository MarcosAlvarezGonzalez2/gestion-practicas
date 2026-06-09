package com.example.practicas.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
/**
 * Entidad que representa un convenio de prácticas.
 *
 * <p>Mapea la tabla {@code Convenios} de la base de datos y recoge la relación
 * entre un estudiante, una empresa y sus tutores durante el período de prácticas.</p>
 *
 * <ul>
 *     <li>{@code id}: Identificador único del convenio.</li>
 *     <li>{@code empresa}: Empresa participante en el convenio.</li>
 *     <li>{@code estudiante}: Estudiante asociado al convenio.</li>
 *     <li>{@code tutorAcademico}: Tutor académico responsable del seguimiento.</li>
 *     <li>{@code tutorEmpresa}: Tutor de empresa responsable del seguimiento.</li>
 *     <li>{@code fechaInicio}: Fecha de inicio del convenio.</li>
 *     <li>{@code fechaFin}: Fecha de fin del convenio.</li>
 *     <li>{@code estado}: Estado actual del convenio {@link Estado}.</li>
 * </ul>
 *
 * @see Empresa
 * @see Estudiante
 * @see Tutor
 * @see Estado
 * @author
 * @since 1.0
 */
@Entity
@Table(name = "Convenios")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Convenio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_convenio")
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_empresa")
    private Empresa empresa;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_estudiante")
    private Estudiante estudiante;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_tutor_academico")
    private Tutor tutoresAcademico;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_tutor_empresa")
    private Tutor tutoresEmpresa;
   private LocalDate fechaInicio;
   private LocalDate fechaFin;
    @Enumerated(EnumType.STRING)
    private Estado estado;
}
