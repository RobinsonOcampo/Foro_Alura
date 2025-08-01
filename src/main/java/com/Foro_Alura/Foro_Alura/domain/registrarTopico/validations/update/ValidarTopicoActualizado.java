package com.Foro_Alura.Foro_Alura.domain.registrarTopico.validations.update;

import com.Foro_Alura.Foro_Alura.domain.curso.dto.ActualizarCursoDTO;
import com.Foro_Alura.Foro_Alura.domain.registrarTopico.dto.ActualizarTopicoDTO;

public interface ValidarTopicoActualizado {
    void validate (ActualizarTopicoDTO data);
}
