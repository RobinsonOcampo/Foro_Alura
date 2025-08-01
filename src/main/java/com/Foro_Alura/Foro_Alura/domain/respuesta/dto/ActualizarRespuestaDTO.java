package com.Foro_Alura.Foro_Alura.domain.respuesta.dto;

import org.apache.commons.lang3.Validate;

public record ActualizarRespuestaDTO(
        String mensaje,
        Boolean solucion,
        Boolean borrado
) {


}
