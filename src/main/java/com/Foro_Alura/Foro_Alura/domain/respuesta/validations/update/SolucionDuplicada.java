package com.Foro_Alura.Foro_Alura.domain.respuesta.validations.update;

import com.Foro_Alura.Foro_Alura.domain.registrarTopico.Estado;
import com.Foro_Alura.Foro_Alura.domain.registrarTopico.repository.TopicoRepository;
import com.Foro_Alura.Foro_Alura.domain.respuesta.Respuesta;
import com.Foro_Alura.Foro_Alura.domain.respuesta.dto.ActualizarRespuestaDTO;
import com.Foro_Alura.Foro_Alura.domain.respuesta.repository.RespuestaRepository;
import jakarta.xml.bind.ValidationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class SolucionDuplicada implements ValidarRespuestaActualizada {

    @Autowired
    private RespuestaRepository respuestaRepository;

    @Autowired
    private TopicoRepository topicoRepository;

    @Override
    public void validate(ActualizarRespuestaDTO data, Long respuestaId) throws ValidationException {
        if(data.solucion()){
            Respuesta respuesta = respuestaRepository.getReferenceById(respuestaId);
            var topicoResuelto = topicoRepository.getReferenceById(respuesta.getTopico().getId());
            if (topicoResuelto.getEstado() == Estado.CLOSED){
                throw new ValidationException("Este topico esta listo");
            }
        }

    }
}
