package com.Foro_Alura.Foro_Alura.domain.usuario.dto;

import com.Foro_Alura.Foro_Alura.domain.usuario.Role;

public record ActualizarUsuarioDTO(
        String password,
        Role role,
        String nombre,
        String apellido,
        String email,
        Boolean enabled
) {
}
