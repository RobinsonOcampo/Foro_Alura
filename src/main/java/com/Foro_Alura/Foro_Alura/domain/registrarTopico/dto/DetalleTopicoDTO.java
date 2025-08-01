package com.Foro_Alura.Foro_Alura.domain.registrarTopico.dto;

import com.Foro_Alura.Foro_Alura.domain.curso.Categoria;
import com.Foro_Alura.Foro_Alura.domain.registrarTopico.Estado;
import com.Foro_Alura.Foro_Alura.domain.registrarTopico.Topico;

import java.time.LocalDateTime;

public record DetalleTopicoDTO(
        Long id,
        String titulo,
        String mensaje,
        LocalDateTime fechaCreacion,
        LocalDateTime ultimaActualizacion,
        Estado estado,
        String usuario,
        String curso,
        Categoria categoriaCurso
) {
    public DetalleTopicoDTO(Topico topico) {
        this(
                topico.getId(),
                topico.getTitulo(),
                topico.getMensaje(),
                topico.getFechaCreacion(),
                topico.getUltimaActualizacion(),
                topico.getEstado(),
                topico.getUsuario().getUsername(),
                topico.getCurso().getName(),
                topico.getCurso().getCategoria()
        );
    }
}
