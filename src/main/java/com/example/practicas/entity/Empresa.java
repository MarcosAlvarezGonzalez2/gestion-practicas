package com.example.practicas.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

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
