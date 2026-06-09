package com.example.practicas.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
/**
 * Entidad que representa el seguimiento periódico de un convenio de prácticas.
 *
 * <p>Mapea la tabla {@code Seguimientos} de la base de datos y registra
 * las actividades realizadas por el estudiante durante el período de prácticas.</p>
 *
 * <ul>
 *     <li>{@code id}: Identificador único del seguimiento.</li>
 *     <li>{@code convenio}: Convenio asociado al seguimiento.</li>
 *     <li>{@code fecha}: Fecha en la que se realizó el seguimiento.</li>
 *     <li>{@code descripcion}: Descripción de las actividades realizadas.</li>
 *     <li>{@code horasRealizadas}: Número de horas realizadas en el seguimiento.</li>
 *     <li>{@code observaciones}: Observaciones adicionales sobre el seguimiento.</li>
 * </ul>
 *
 * @see Convenio
 * @author
 * @since 1.0
 */
@Entity
@Table(name = "Seguimientos")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Seguimiento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_seguimiento")
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_convenio")
    private Convenio convenio;
    @Column(name = "fecha")
    private LocalDate fecha;
    @Column(name = "Descripcion")
    private String descripcion;
    @Column(name = "horas_realizadas")
    private Integer horasRealizadas;
    @Column(name = "Observaciones")
    private String observaciones;

}
