package com.Foro_Alura.Foro_Alura.domain.usuario.validations.create;

import com.Foro_Alura.Foro_Alura.domain.usuario.dto.CrearUsuarioDTO;
import jakarta.xml.bind.ValidationException;

public interface ValidarCrearUsuario {
    void validate (CrearUsuarioDTO data) throws ValidationException;

}
