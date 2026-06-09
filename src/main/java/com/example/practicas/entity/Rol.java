package com.example.practicas.entity;

/**
 * Enumeración que representa el rol de un usuario en el sistema.
 *
 * <ul>
 *     <li>{@code ADMIN}: Administrador del sistema con acceso total.</li>
 *     <li>{@code TUTOR}: Tutor académico o de empresa responsable del seguimiento.</li>
 *     <li>{@code ESTUDIANTE}: Estudiante en período de prácticas.</li>
 *     <li>{@code EMPRESA}: Representante de una empresa colaboradora.</li>
 * </ul>
 *
 * @author
 * @since 1.0
 */
public enum Rol {
    ADMIN,TUTOR,ESTUDIANTE,EMPRESA
}
