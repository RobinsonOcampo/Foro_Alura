package com.Foro_Alura.Foro_Alura.domain.usuario.repository;

import com.Foro_Alura.Foro_Alura.domain.usuario.Usuario;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Repository;


@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    UserDetails findByUsername(String username);

    UserDetails findByEmail(String email);

    Page<Usuario> findAllByEnabledTrue(Pageable pageable);

    Usuario getReferenceById(Long id);

    Page<Usuario> findAll(Pageable pageable);

    Usuario getReferenceByUsername(String username);

    Boolean existsByUsername(String username);


    Object existById(@NotNull Long aLong);
}
