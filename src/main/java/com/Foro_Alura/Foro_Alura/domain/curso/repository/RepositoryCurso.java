package com.Foro_Alura.Foro_Alura.domain.curso.repository;

import com.Foro_Alura.Foro_Alura.domain.curso.Curso;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.awt.print.Pageable;

@Repository
public interface RepositoryCurso extends JpaRepository<Curso, Long> {
    Page<Curso> findByActivoTrue(Pageable pageable);
}
