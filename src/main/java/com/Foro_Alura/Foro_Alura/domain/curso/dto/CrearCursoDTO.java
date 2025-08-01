package com.Foro_Alura.Foro_Alura.domain.curso.dto;

import com.Foro_Alura.Foro_Alura.domain.curso.Categoria;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CrearCursoDTO(
        @NotBlank String name,
        @NotNull Categoria categoria) {
}
