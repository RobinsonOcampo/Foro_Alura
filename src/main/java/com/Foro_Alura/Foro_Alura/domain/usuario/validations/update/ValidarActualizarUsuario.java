package com.Foro_Alura.Foro_Alura.domain.usuario.validations.update;

import com.Foro_Alura.Foro_Alura.domain.usuario.dto.ActualizarUsuarioDTO;
import jakarta.xml.bind.ValidationException;

public interface ValidarActualizarUsuario {
    void validate (ActualizarUsuarioDTO data) throws ValidationException;
}
