package com.example.practicas.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
/**
 * Entidad que representa una empresa colaboradora.
 *
 * <p>Mapea la tabla {@code Empresas} de la base de datos y almacena
 * la información de las empresas que participan en los convenios de prácticas.</p>
 *
 * <ul>
 *     <li>{@code id}: Identificador único de la empresa.</li>
 *     <li>{@code nombre}: Nombre de la empresa.</li>
 *     <li>{@code cif}: CIF identificativo de la empresa.</li>
 *     <li>{@code direccion}: Dirección física de la empresa.</li>
 *     <li>{@code email}: Correo electrónico de contacto.</li>
 *     <li>{@code telefono}: Número de teléfono de contacto.</li>
 *     <li>{@code sector}: Sector al que pertenece la empresa.</li>
 *     <li>{@code personaContacto}: Nombre de la persona de contacto.</li>
 * </ul>
 *
 * @author
 * @since 1.0
 */
@Entity
@Table(name = "Empresas")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Empresa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(unique = true, nullable = false,name = "id_empresa")
    private Long id;
    @Column(name = "nombre")
    private String nombre;
    @Column(name = "cif")
    private String cif;
    @Column(name = "direccion")
    private String direccion;
    @Column(name = "correo")
    private String email;
    @Column(name = "telefono")
    private String telefono;
    @Column(name = "sector")
    private String sector;
    @Column(name = "persona_contacto")
    private String personaContacto;

}
