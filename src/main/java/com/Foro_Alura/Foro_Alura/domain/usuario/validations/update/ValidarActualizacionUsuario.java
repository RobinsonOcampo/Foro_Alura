package com.Foro_Alura.Foro_Alura.domain.usuario.validations.update;

import com.Foro_Alura.Foro_Alura.domain.usuario.dto.ActualizarUsuarioDTO;
import com.Foro_Alura.Foro_Alura.domain.usuario.repository.UsuarioRepository;
import jakarta.xml.bind.ValidationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ValidarActualizacionUsuario implements ValidarActualizarUsuario {

    @Autowired
    private UsuarioRepository repository;

    @Override
    public void validate (ActualizarUsuarioDTO data) throws ValidationException {
        if(data.email() != null) {
            var emailDuplicado = repository.findByEmail(data.email());
            if(emailDuplicado !=null ){
                throw new ValidationException("Este email ya se encuentra registrado");
            }
        }
    }

}
