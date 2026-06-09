package com.example.practicas.service.imp;

import com.example.practicas.entity.Firma;
import com.example.practicas.exception.ownexception.ResourceNotFoundException;
import com.example.practicas.repository.ConvenioRepository;
import com.example.practicas.repository.FirmaRepository;
import com.example.practicas.service.FirmaService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class FirmaServiceImp  implements FirmaService {

    private final FirmaRepository firmaRepository;
    private final ConvenioRepository convenioRepository;

    @Override
    public String firmaGenerar(Long idConvenio) {
        String nombreDelFirmado= SecurityContextHolder.getContext().getAuthentication().getName();
        String uuid = UUID.randomUUID().toString();
        Firma firma = Firma.builder()
                .convenios(convenioRepository.findById(idConvenio)
                        .orElseThrow(()->new ResourceNotFoundException("No se ha encontrado el convenio")))
                .firmadoPor(nombreDelFirmado)
                .fechaFirma(LocalDate.now())
                .codigoFirma(uuid)
                .build();
        firmaRepository.save(firma);
        return uuid;
    }
}
