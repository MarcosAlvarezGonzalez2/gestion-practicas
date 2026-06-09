package com.example.practicas.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
/**
 * Entidad que representa un tutor en el sistema.
 *
 * <p>Mapea la tabla {@code Tutores} de la base de datos y almacena
 * la información de los tutores académicos y de empresa responsables
 * del seguimiento de los convenios de prácticas.</p>
 *
 * <ul>
 *     <li>{@code id}: Identificador único del tutor.</li>
 *     <li>{@code nombre}: Nombre del tutor.</li>
 *     <li>{@code apellido}: Apellido del tutor.</li>
 *     <li>{@code email}: Correo electrónico del tutor.</li>
 *     <li>{@code telefono}: Número de teléfono del tutor.</li>
 *     <li>{@code tipo}: Tipo de tutor {@link Tipo}.</li>
 * </ul>
 *
 * @see Tipo
 * @author
 * @since 1.0
 */
@Entity
@Table(name = "Tutores")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Tutor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(unique = true, nullable = false,name = "id_tutor")
    private Long id;
    @Column(name = "nombre")
    private String nombre;
    @Column(name = "apellidos")
    private String apellido;
    @Column(name = "correo")
    private String email;
    @Column(name = "telefono")
    private String telefono;
    @Enumerated(EnumType.STRING)
    @Column(name = "tipo")
    private Tipo tipo;
}
