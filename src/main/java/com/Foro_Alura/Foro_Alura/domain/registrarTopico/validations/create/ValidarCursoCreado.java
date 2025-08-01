package com.Foro_Alura.Foro_Alura.domain.registrarTopico.validations.create;

import com.Foro_Alura.Foro_Alura.domain.curso.repository.RepositoryCurso;
import com.Foro_Alura.Foro_Alura.domain.registrarTopico.dto.CrearTopicoDTO;
import jakarta.validation.ValidationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component

public class ValidarCursoCreado implements ValidarTopicoCreado {

    @Autowired
    private RepositoryCurso repository;

    @Override
    public void validate(CrearTopicoDTO data) {
        var existeCurso = repository.existsById(data.cursoId());
        if (!existeCurso) {
            throw new ValidationException("Este curso no existe");
        }

        var cursoHabilitado = repository.findById(data.cursoId()).get().getActivo();
        if (!cursoHabilitado) {
            throw new ValidationException("Este curso no está habilitado");
        }
    }


}
