package com.example.practicas.dto.request;

import com.example.practicas.entity.Empresa;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO de petición para actualizar una empresa existente.
 *
 * <p>Contiene los campos modificables de la entidad {@link Empresa}.
 * Todos los campos son opcionales; solo se actualizarán los que se envíen en la petición.</p>
 *
 * <ul>
 *     <li>{@code nombre}: Nuevo nombre de la empresa.</li>
 *     <li>{@code direccion}: Nueva dirección de la empresa.</li>
 *     <li>{@code email}: Nuevo correo electrónico de contacto.</li>
 *     <li>{@code telefono}: Nuevo número de teléfono de contacto.</li>
 *     <li>{@code personaContacto}: Nombre de la nueva persona de contacto.</li>
 * </ul>
 *
 * @see Empresa
 * @author
 * @since 1.0
 */
@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ActualizarEmpresasRequest {
    private String nombre;
    private String direccion;
    private String email;
    private String telefono;
    private String personaContacto;
}
