package com.example.practicas.service;

public interface PdfService {
    byte[] informePracticas(Long idConvenio);
    byte[]certificadoFinal(Long id);
}
