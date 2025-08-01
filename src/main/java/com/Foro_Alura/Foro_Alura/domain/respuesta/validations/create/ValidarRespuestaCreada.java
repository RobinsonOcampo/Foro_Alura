package com.Foro_Alura.Foro_Alura.domain.respuesta.validations.create;

import com.Foro_Alura.Foro_Alura.domain.respuesta.dto.CrearRespuestaDTO;
import jakarta.xml.bind.ValidationException;

public interface ValidarRespuestaCreada {
    void validate(CrearRespuestaDTO data) throws ValidationException;
}
