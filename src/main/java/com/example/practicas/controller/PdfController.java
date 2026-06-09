package com.example.practicas.controller;

import com.example.practicas.service.PdfService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controlador REST para la generación y descarga de documentos PDF.
 *
 * <p>Expone endpoints para generar y descargar informes y certificados en formato PDF.</p>
 *
 * <p>Endpoints disponibles:</p>
 * <ul>
 *     <li>{@code GET /api/pdf/informe/{id}}: Descarga el informe de prácticas en PDF.</li>
 *     <li>{@code GET /api/pdf/certificado/{id}}: Descarga el certificado final en PDF.</li>
 * </ul>
 *
 * <p>Delega la lógica de generación en {@link PdfService}.</p>
 *
 * @see PdfService
 * @author
 * @since 1.0
 */

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/pdf")
public class PdfController {
    private final PdfService pdfService;

    /**
     * Genera y descarga el informe de prácticas en formato PDF.
     *
     * @param id identificador de la práctica para generar el informe.
     * @return {@link ResponseEntity} con el contenido PDF como {@code byte[]} y HTTP 200.
     */
    @Operation(summary = "Crear informe en pdf")
    @ApiResponse(responseCode = "200",description = "Informe creado correctamente")
    @ApiResponse(responseCode = "400",description = "Informe error al crear")
    @GetMapping("/informe/{id}")
    public ResponseEntity<byte[]> informePdf(@PathVariable Long id){
        byte[]pdf=pdfService.informePracticas(id);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,"attachment; filename=informe.pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }
    /**
     * Genera y descarga el certificado final en formato PDF.
     *
     * @param id identificador del estudiante para generar el certificado.
     * @return {@link ResponseEntity} con el contenido PDF como {@code byte[]} y HTTP 200.
     */
    @Operation(summary = "Crear certificaciones del pdf")
    @ApiResponse(responseCode = "200",description = "Certificacion creada correctamente")
    @ApiResponse(responseCode = "400",description = "Certificacion error al crear")
    @GetMapping("/certificado/{id}")
    public ResponseEntity<byte[]>certificadoPdf(@PathVariable Long id){
        byte[]pdf=pdfService.certificadoFinal(id);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,"attachment; filename=certificado.pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }


}
