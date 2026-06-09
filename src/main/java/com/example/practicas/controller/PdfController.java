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

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/pdf")
public class PdfController {
    private final PdfService pdfService;
    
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
