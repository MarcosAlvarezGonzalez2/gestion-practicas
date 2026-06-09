package com.example.practicas.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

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
    private Convenio convenios;

    @Column(name = "firmado_por")
    private String firmadoPor;

    @Column(name = "fecha_firma")
    private LocalDate fechaFirma;

    @Column(name = "codigo_firma")
    private String codigoFirma;
}
