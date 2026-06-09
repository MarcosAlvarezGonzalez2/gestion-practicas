package com.example.practicas.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
/**
 * Entidad que representa un estudiante en prácticas.
 *
 * <p>Mapea la tabla {@code Estudiantes} de la base de datos y almacena
 * la información personal y académica de los estudiantes.</p>
 *
 * <ul>
 *     <li>{@code id}: Identificador único del estudiante.</li>
 *     <li>{@code nombre}: Nombre del estudiante.</li>
 *     <li>{@code apellido}: Apellido del estudiante.</li>
 *     <li>{@code dni}: DNI identificativo del estudiante.</li>
 *     <li>{@code email}: Correo electrónico del estudiante.</li>
 *     <li>{@code telefono}: Número de teléfono del estudiante.</li>
 *     <li>{@code cicloFormativo}: Ciclo formativo en el que está matriculado.</li>
 *     <li>{@code curso}: Curso académico del estudiante.</li>
 *     <li>{@code fechaAlta}: Fecha de alta del estudiante en el sistema.</li>
 * </ul>
 *
 * @author
 * @since 1.0
 */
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
