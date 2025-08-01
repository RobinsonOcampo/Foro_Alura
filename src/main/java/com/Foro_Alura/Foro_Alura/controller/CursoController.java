package com.Foro_Alura.Foro_Alura.controller;

import com.Foro_Alura.Foro_Alura.domain.curso.Curso;
import com.Foro_Alura.Foro_Alura.domain.curso.dto.ActualizarCursoDTO;
import com.Foro_Alura.Foro_Alura.domain.curso.dto.CrearCursoDTO;
import com.Foro_Alura.Foro_Alura.domain.curso.dto.DetalleCursoDTO;
import com.Foro_Alura.Foro_Alura.domain.curso.repository.RepositoryCurso;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.awt.print.Pageable;

@RestController
@RequestMapping("/cursos")
@SecurityRequirement(name ="bearer-key")
@Tag(name = "Curso", description = "Depende de la categoria que se escoja nuestro usuario" )
public class CursoController {

    @Autowired
    private RepositoryCurso repository;

    @PostMapping
    @Transactional
    @Operation(summary = "Registra un nuevo curso")
    public ResponseEntity<DetalleCursoDTO> crearTopico(@RequestBody @Valid CrearCursoDTO crearCursoDTO,
                                                       UriComponentsBuilder uriBuilder) {
        Curso curso = new Curso(crearCursoDTO);
        repository.save(curso);
        var uri = uriBuilder.path("/cursos/{i}").buildAndExpand(curso.getId()).toUri();
        return ResponseEntity.created(uri).body(new DetalleCursoDTO(curso));

    }
    @GetMapping
    @Operation(summary = "Obtiene todos los cursos")
    public ResponseEntity<Page<DetalleCursoDTO>> obtenerTodosLosCursos(@RequestParam(defaultValue = "0") int page,
                                                                       @RequestParam(defaultValue = "10") int size) {
        var pageable = org.springframework.data.domain.PageRequest.of(page, size);
        var cursos = repository.findAll(pageable).map(DetalleCursoDTO::new);
        return ResponseEntity.ok(cursos);
    }
    @GetMapping("/activos")
    @Operation(summary = "Obtiene los cursos activos")
    public ResponseEntity<Page<DetalleCursoDTO>> obtenerCursosActivos(@RequestParam(defaultValue = "0") int page,
                                                                      @RequestParam(defaultValue = "10") int size) {
        var pageable = org.springframework.data.domain.PageRequest.of(page, size);
        var cursos = repository.findByActivoTrue((Pageable) pageable).map(DetalleCursoDTO::new);
        return ResponseEntity.ok(cursos);
    }
    @GetMapping("/{id}")
    @Operation(summary = "Obtiene un curso por su ID")
    public ResponseEntity<DetalleCursoDTO> obtenerCursoPorId(@PathVariable Long id) {
        return repository.findById(id)
                .map(curso -> ResponseEntity.ok(new DetalleCursoDTO(curso)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    @Transactional
    @Operation(summary = "Aqui actualiza el nombre de la categoria")
    public ResponseEntity<DetalleCursoDTO> actualizarCurso (@RequestBody @Valid ActualizarCursoDTO actualizaCursoDTO, @PathVariable Long id) {

        Curso curso = repository.getReferenceById(id);

        curso.actualizarCurso(actualizaCursoDTO);

        var datosDelCurso = new DetalleCursoDTO(
                curso.getId(),
                curso.getName(),
                curso.getCategoria(),
                curso.getActivo()
                );

        return ResponseEntity.ok(datosDelCurso);
    }
    @DeleteMapping("/{id}")
    @Transactional
    @Operation(summary = "Eliminar un curso")
    public ResponseEntity<?> eliminarCurso(@PathVariable Long id){
        Curso curso = repository.getReferenceById(id);
        curso.eliminarCurso();
        return ResponseEntity.noContent().build();
    }


}

