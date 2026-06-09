package com.example.practicas.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
/**
 * Entidad que representa la firma de un convenio de prácticas.
 *
 * <p>Mapea la tabla {@code firmas} de la base de datos y almacena
 * la información relativa a la firma de un convenio por parte de un firmante.</p>
 *
 * <ul>
 *     <li>{@code id}: Identificador único de la firma.</li>
 *     <li>{@code convenio}: Convenio asociado a la firma.</li>
 *     <li>{@code firmadoPor}: Nombre o identificador de quien firma el convenio.</li>
 *     <li>{@code fechaFirma}: Fecha en la que se realizó la firma.</li>
 *     <li>{@code codigoFirma}: Código único generado para validar la firma.</li>
 * </ul>
 *
 * @see Convenio
 * @author
 * @since 1.0
 */
@Entity
@Table(name = "firmas")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Firma {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "convenio_id")
    private Convenio convenio;

    @Column(name = "firmado_por")
    private String firmadoPor;

    @Column(name = "fecha_firma")
    private LocalDate fechaFirma;

    @Column(name = "codigo_firma")
    private String codigoFirma;
}
