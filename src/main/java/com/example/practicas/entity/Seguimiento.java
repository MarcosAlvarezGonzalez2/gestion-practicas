package com.example.practicas.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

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
