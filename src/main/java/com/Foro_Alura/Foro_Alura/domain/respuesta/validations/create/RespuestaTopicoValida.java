package com.Foro_Alura.Foro_Alura.domain.respuesta.validations.create;

import com.Foro_Alura.Foro_Alura.domain.registrarTopico.Estado;
import com.Foro_Alura.Foro_Alura.domain.registrarTopico.repository.TopicoRepository;
import com.Foro_Alura.Foro_Alura.domain.respuesta.dto.CrearRespuestaDTO;
import jakarta.xml.bind.ValidationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class RespuestaTopicoValida implements ValidarRespuestaCreada {

    @Autowired
    private TopicoRepository repository;

    @Override
    public void validate(CrearRespuestaDTO data) throws ValidationException {
        var topicoExiste = repository.existsById(data.topicoId());

        if (!topicoExiste) {
            throw new ValidationException("Este topico no se encuentra");
        }

        var topico = repository.getReferenceById(data.topicoId());

        if (topico.getEstado() != Estado.OPEN) {
            throw new ValidationException("Este topico no está abierto");
        }
    }
}
