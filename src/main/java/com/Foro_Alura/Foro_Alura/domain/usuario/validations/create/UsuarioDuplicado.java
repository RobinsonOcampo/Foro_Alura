package com.Foro_Alura.Foro_Alura.domain.usuario.validations.create;

import com.Foro_Alura.Foro_Alura.domain.registrarTopico.dto.CrearTopicoDTO;
import com.Foro_Alura.Foro_Alura.domain.usuario.dto.CrearUsuarioDTO;
import com.Foro_Alura.Foro_Alura.domain.usuario.repository.UsuarioRepository;
import jakarta.xml.bind.ValidationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class UsuarioDuplicado implements ValidarCrearUsuario {

    @Autowired
    private UsuarioRepository repository;

    @Override
    public void validate(CrearUsuarioDTO data) throws ValidationException {
        var usuarioDuplicado = repository.findByUsername(data.username());
        if (usuarioDuplicado != null) {
            throw new ValidationException("Este usuario ya existe");
        }

        var emailDuplicado = repository.findByEmail(data.email());
        if (emailDuplicado != null) {
            throw new ValidationException("Este email ya existe.");
        }

    }

}

