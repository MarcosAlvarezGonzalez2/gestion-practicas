package com.example.practicas.service;
import com.example.practicas.dto.request.ActualizarConvenioRequest;
import com.example.practicas.dto.request.CrearConvenioRequest;
import com.example.practicas.dto.response.ConvenioResponse;
import org.springframework.stereotype.Service;

import java.util.List;

public interface ConvenioService {
    List<ConvenioResponse> listarConvenios();
    ConvenioResponse crearConvenio(CrearConvenioRequest convenio);
    ConvenioResponse actualizarConvenio(ActualizarConvenioRequest convenio, Long id);

}
