package com.example.practicas.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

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
