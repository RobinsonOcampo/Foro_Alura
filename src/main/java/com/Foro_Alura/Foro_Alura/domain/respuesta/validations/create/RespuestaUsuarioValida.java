package com.Foro_Alura.Foro_Alura.domain.respuesta.validations.create;

import com.Foro_Alura.Foro_Alura.domain.respuesta.dto.CrearRespuestaDTO;
import com.Foro_Alura.Foro_Alura.domain.usuario.repository.UsuarioRepository;
import jakarta.xml.bind.ValidationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class RespuestaUsuarioValida implements ValidarRespuestaCreada {

    @Autowired
    private UsuarioRepository repository;

    @Override
    public void validate(CrearRespuestaDTO data) throws ValidationException {
        var usuarioExiste = repository.existsById(data.usuarioId());

        if (!usuarioExiste) {
            throw new ValidationException("Este usuario no se encuentra");
        }

        var usuario = repository.getReferenceById(data.usuarioId());

        if (!usuario.isEnabled()) {
            throw new ValidationException("Este usuario está inhabilitado");
        }
    }
}
