package com.Foro_Alura.Foro_Alura.domain.registrarTopico.dto;

import com.Foro_Alura.Foro_Alura.domain.registrarTopico.Estado;

public record ActualizarTopicoDTO(
        String titulo,
        String mensaje,
        Estado estado,
        Long cursoId ) {
}
