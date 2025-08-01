package com.Foro_Alura.Foro_Alura.domain.curso.dto;

import com.Foro_Alura.Foro_Alura.domain.curso.Categoria;

public record ActualizarCursoDTO(
        String name,
        Categoria categoria,
        Boolean activo) {
}
