package com.Foro_Alura.Foro_Alura.domain.respuesta.validations.update;

import com.Foro_Alura.Foro_Alura.domain.respuesta.dto.ActualizarRespuestaDTO;
import jakarta.xml.bind.ValidationException;

public interface ValidarRespuestaActualizada {
    void validate (ActualizarRespuestaDTO data, Long respuestaId) throws ValidationException;
}
