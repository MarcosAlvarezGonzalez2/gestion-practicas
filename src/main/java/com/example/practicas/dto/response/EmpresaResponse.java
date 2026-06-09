package com.example.practicas.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
/**
 * DTO de respuesta con los datos de una empresa.
 *
 * <p>Devuelve la información de una empresa registrada en el sistema.</p>
 *
 * <ul>
 *     <li>{@code id}: Identificador único de la empresa.</li>
 *     <li>{@code cif}: CIF identificativo de la empresa.</li>
 *     <li>{@code nombre}: Nombre de la empresa.</li>
 *     <li>{@code direccion}: Dirección física de la empresa.</li>
 *     <li>{@code email}: Correo electrónico de contacto.</li>
 *     <li>{@code telefono}: Número de teléfono de contacto.</li>
 *     <li>{@code sector}: Sector al que pertenece la empresa.</li>
 * </ul>
 *
 * @author
 * @since 1.0
 */
@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmpresaResponse {
    private Long id;
    private String cif;
    private String nombre;
    private String direccion;
    private String email;
    private String telefono;
    private String sector;
}
