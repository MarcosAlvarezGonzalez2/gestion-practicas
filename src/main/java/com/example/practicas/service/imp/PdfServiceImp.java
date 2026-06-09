package com.example.practicas.service.imp;

import com.example.practicas.dto.response.ConvenioResponse;
import com.example.practicas.dto.response.EvaluacionResponse;
import com.example.practicas.dto.response.SeguimientoResponse;
import com.example.practicas.exception.ownexception.BusinessException;
import com.example.practicas.exception.ownexception.PdfGenerationException;
import com.example.practicas.mapper.ConvenioMapper;
import com.example.practicas.mapper.EvaluacionMapper;
import com.example.practicas.mapper.SeguimientoMapper;
import com.example.practicas.repository.ConvenioRepository;
import com.example.practicas.repository.EvaluacionRepository;
import com.example.practicas.repository.SeguimientoRepository;
import com.example.practicas.service.FirmaService;
import com.example.practicas.service.PdfService;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;

/**
 * Implementación del servicio para la generación de documentos PDF.
 *
 * <p>Genera documentos PDF usando la librería iText, incluyendo
 * informes de prácticas y certificados finales con firma digital simulada.</p>
 *
 * @see PdfService
 * @see FirmaService
 * @author
 * @since 1.0
 */
@Service
@RequiredArgsConstructor
public class PdfServiceImp implements PdfService {
    private final ConvenioRepository convenioRepository;
    private final ConvenioMapper  convenioMapper;
    private final SeguimientoRepository seguimientoRepository;
    private final SeguimientoMapper seguimientoMapper;
    private final EvaluacionRepository evaluacionRepository;
    private final EvaluacionMapper evaluacionMapper;
    private final FirmaService firmaService;

    /**
     * Genera un informe de prácticas en formato PDF para un convenio dado.
     *
     * <p>Incluye datos del alumno, empresa, tutores, periodo, horas realizadas,
     * evaluaciones y comentarios finales.</p>
     *
     * @param idConvenio Identificador del convenio del que generar el informe.
     * @return Array de bytes con el contenido del PDF generado.
     * @throws BusinessException si no existe el convenio, seguimiento o evaluación.
     * @throws PdfGenerationException si ocurre un error durante la generación del PDF.
     */
    public byte[] informePracticas(Long idConvenio){
        ConvenioResponse convenioResponse=convenioMapper.toResponse(convenioRepository.findById(idConvenio)
                .orElseThrow(() -> new BusinessException("Convenio no existente")));
        SeguimientoResponse seguimientoResponse= seguimientoMapper.toResponse(seguimientoRepository.findByConvenio(convenioMapper.toEntity(convenioResponse))
                .orElseThrow(() -> new BusinessException("Convenio no existente")));
        EvaluacionResponse evaluacionResponse=evaluacionMapper.toResponse(evaluacionRepository.findByConvenio(convenioMapper.toEntity(convenioResponse))
                .orElseThrow(() -> new BusinessException("Evaluacion no existente")));
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        Document document=new Document();
        try {
            PdfWriter.getInstance(document,outputStream);
            document.open();
            document.add(new Paragraph("Nombre Alumno:"+
                    convenioResponse.getEstudiante().getNombre()+" "+convenioResponse.getEstudiante().getApellido()+"\n"));
            document.add(new Paragraph("Nombre de la Empresa: "
                    +convenioResponse.getEmpresa().getNombre()+"\n"));
            document.add(new Paragraph("Nombre del Tutor Academico: "
                    +convenioResponse.getTutorAcademico().getNombre()+"\n"));
            document.add(new Paragraph("Nombre del Tutor Practicas: "
                    +convenioResponse.getTutorEmpresa().getNombre()+"\n"));
            document.add(new Paragraph("Periodo: "
                    +convenioResponse.getFechaInicio()+" - "+convenioResponse.getFechaFin()+"\n"));
            document.add(new Paragraph("Horas realizadas: "
                    +seguimientoResponse.getHorasRealizadas()));
            document.add(new Paragraph("Evaluaciones: \n"
                    +"Nota de Actitud: "+evaluacionResponse.getNotaActitud()+"\n"
                    +"Nota Tecnica: "+evaluacionResponse.getNotaTecnica()+"\n"
                    +"Nota de Asistencia: "+evaluacionResponse.getNotaAsistencia()+"\n"));
            document.add(new Paragraph("Comentarios Finales: "+seguimientoResponse.getObservaciones()));
            document.close();
            return outputStream.toByteArray();
        } catch (DocumentException e) {
            throw new PdfGenerationException("Error al generar el PDF: " + e.getMessage());
        }

    }

    /**
     * Genera un certificado final de prácticas en formato PDF para un convenio dado.
     *
     * <p>Incluye datos completos del alumno, empresa, periodo, horas totales
     * y firma digital simulada generada en el momento de la solicitud.</p>
     *
     * @param idConvenio Identificador del convenio del que generar el certificado.
     * @return Array de bytes con el contenido del PDF generado.
     * @throws BusinessException si no existe el convenio o el seguimiento.
     * @throws PdfGenerationException si ocurre un error durante la generación del PDF.
     */
    public byte[] certificadoFinal(Long idConvenio){
        ConvenioResponse convenioResponse=convenioMapper.toResponse(convenioRepository.findById(idConvenio)
                .orElseThrow(() -> new BusinessException("Convenio no existente")));
        SeguimientoResponse seguimientoResponse= seguimientoMapper.toResponse(seguimientoRepository.findByConvenio(convenioMapper.toEntity(convenioResponse))
                .orElseThrow(() -> new BusinessException("Convenio no existente")));
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        Document document=new Document();
        try {
            PdfWriter.getInstance(document,outputStream);
            document.open();

            Paragraph titulo = new Paragraph("CERTIFICADO FINAL DE PRÁCTICAS");
            titulo.setAlignment(Element.ALIGN_CENTER);
            document.add(titulo);
            document.add(new Paragraph("\n"));

            // DATOS DEL ALUMNO
            document.add(new Paragraph("── DATOS DEL ALUMNO ──"));
            document.add(new Paragraph("Nombre: " + convenioResponse.getEstudiante().getNombre()
                    + " " + convenioResponse.getEstudiante().getApellido()));
            document.add(new Paragraph("DNI: " + convenioResponse.getEstudiante().getDni()));
            document.add(new Paragraph("Email: " + convenioResponse.getEstudiante().getEmail()));
            document.add(new Paragraph("Teléfono: " + convenioResponse.getEstudiante().getTelefono()));
            document.add(new Paragraph("Ciclo Formativo: " + convenioResponse.getEstudiante().getCicloFormativo()));
            document.add(new Paragraph("Curso: " + convenioResponse.getEstudiante().getCurso()));
            document.add(new Paragraph("\n"));

            // DATOS DE LA EMPRESA
            document.add(new Paragraph("── DATOS DE LA EMPRESA ──"));
            document.add(new Paragraph("Nombre: " + convenioResponse.getEmpresa().getNombre()));
            document.add(new Paragraph("CIF: " + convenioResponse.getEmpresa().getCif()));
            document.add(new Paragraph("Dirección: " + convenioResponse.getEmpresa().getDireccion()));
            document.add(new Paragraph("Email: " + convenioResponse.getEmpresa().getEmail()));
            document.add(new Paragraph("Teléfono: " + convenioResponse.getEmpresa().getTelefono()));
            document.add(new Paragraph("Sector: " + convenioResponse.getEmpresa().getSector()));
            document.add(new Paragraph("\n"));

            // PERIODO Y HORAS
            document.add(new Paragraph("── PERIODO DE PRÁCTICAS ──"));
            document.add(new Paragraph("Fecha inicio: " + convenioResponse.getFechaInicio()));
            document.add(new Paragraph("Fecha fin: " + convenioResponse.getFechaFin()));
            document.add(new Paragraph("Horas totales realizadas: " + seguimientoResponse.getHorasRealizadas()));
            document.add(new Paragraph("\n"));

            // FIRMA DIGITAL
            document.add(new Paragraph("── FIRMA DIGITAL ──"));
            document.add(new Paragraph("Documento firmado electrónicamente."));
            document.add(new Paragraph("Código de verificación: " + firmaService.firmaGenerar(idConvenio)));

            document.close();
        } catch (DocumentException e) {
            throw new PdfGenerationException("Error al general la exception"+e.getMessage());
        }
        return outputStream.toByteArray();
    }
}
