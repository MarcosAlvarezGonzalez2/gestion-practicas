package com.example.practicas.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "Estudiantes")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Estudiante {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(unique = true, nullable = false,name = "id_estudiante")
    private Long id;
    @Column(name = "nombre")
    private String nombre;
    @Column(name = "apellidos")
    private String apellido;
    @Column(name = "dni")
    private String dni;
    @Column(name = "correo")
    private String email;
    @Column(name = "telefono")
    private String telefono;
    @Column(name = "ciclo_formativo")
    private String cicloFormativo;
    @Column(name = "curso")
    private String curso;
    @Column(name = "fecha_alta")
    private LocalDate fechaAlta;
}
