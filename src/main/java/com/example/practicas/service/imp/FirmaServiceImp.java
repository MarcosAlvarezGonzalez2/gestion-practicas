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
/**
 * Implementación del servicio para la gestión de firmas digitales simuladas.
 *
 * <p>Genera un código UUID único como firma digital simulada, asociándolo
 * al convenio y al usuario autenticado en el sistema.</p>
 *
 * @see FirmaService
 * @author
 * @since 1.0
 */
@Service
@RequiredArgsConstructor
public class FirmaServiceImp  implements FirmaService {

    private final FirmaRepository firmaRepository;
    private final ConvenioRepository convenioRepository;

    /**
     * Genera una firma digital simulada para un convenio.
     *
     * <p>Obtiene el usuario autenticado del contexto de seguridad,
     * genera un UUID único y lo persiste junto con la fecha actual.</p>
     *
     * @param idConvenio Identificador del convenio a firmar.
     * @return Código UUID generado como firma digital simulada.
     * @throws ResourceNotFoundException si no existe un convenio con el ID proporcionado.
     */
    @Override
    public String firmaGenerar(Long idConvenio) {
        String nombreDelFirmado= SecurityContextHolder.getContext().getAuthentication().getName();
        String uuid = UUID.randomUUID().toString();
        Firma firma = Firma.builder()
                .convenio(convenioRepository.findById(idConvenio)
                        .orElseThrow(()->new ResourceNotFoundException("No se ha encontrado el convenio")))
                .firmadoPor(nombreDelFirmado)
                .fechaFirma(LocalDate.now())
                .codigoFirma(uuid)
                .build();
        firmaRepository.save(firma);
        return uuid;
    }
}
