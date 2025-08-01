package com.Foro_Alura.Foro_Alura.controller;

import com.Foro_Alura.Foro_Alura.domain.usuario.Usuario;
import com.Foro_Alura.Foro_Alura.domain.usuario.dto.ActualizarUsuarioDTO;
import com.Foro_Alura.Foro_Alura.domain.usuario.dto.CrearUsuarioDTO;
import com.Foro_Alura.Foro_Alura.domain.usuario.dto.DetalleUsuarioDTO;
import com.Foro_Alura.Foro_Alura.domain.usuario.repository.UsuarioRepository;
import com.Foro_Alura.Foro_Alura.domain.usuario.validations.create.ValidarCrearUsuario;
import com.Foro_Alura.Foro_Alura.domain.usuario.validations.update.ValidarActualizarUsuario;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.xml.bind.ValidationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;

@RestController
@RequestMapping
@SecurityRequirement(name = "bearer-key")
@Tag(name = "Usuario", description = "Crea tus topicos y tambien publicas tu respuesta")
public class UsuarioController {
    @Autowired
    private UsuarioRepository repository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    @Autowired
    List<ValidarCrearUsuario> crearValidador;

    @Autowired
    List<ValidarActualizarUsuario> actualizarValidador;

    @PostMapping
    @Transactional
    @Operation(summary = "Registra un nuevo usuario en la BD")
    public ResponseEntity<DetalleUsuarioDTO> crearUsuario(@RequestBody @Valid CrearUsuarioDTO crearUsuarioDTO,
                                                          UriComponentsBuilder uriBuilder) {

        crearValidador.forEach(v -> {
            try {
                v.validate(crearUsuarioDTO);
            } catch (ValidationException e) {
                throw new RuntimeException(e);
            }
        });

        String hashedPassword = passwordEncoder.encode(crearUsuarioDTO.password());
        Usuario usuario = new Usuario(crearUsuarioDTO, hashedPassword);

        repository.save(usuario);

        var uri = uriBuilder.path("/usuarios/{username}").buildAndExpand(usuario.getUsername()).toUri();
        return ResponseEntity.created(uri).body(new DetalleUsuarioDTO(usuario));
    }

    @GetMapping("/all")
    @Operation(summary = "Enumera todos los usuarios independientemente de su estado")
    public ResponseEntity<Page<DetalleUsuarioDTO>> LeerTodosUsuarios(@PageableDefault(size = 5) Pageable pageable) {
        var pagina = repository.findAll(pageable).map(DetalleUsuarioDTO::new);
        return ResponseEntity.ok(pagina);
    }

    @GetMapping
    @Operation(summary = "Lista solo usuarios habilitados")
    public ResponseEntity<Page<DetalleUsuarioDTO>> LeerUsuariosActivos(@PageableDefault(size = 5) Pageable pageable) {
        var pagina = repository.findAllByEnabledTrue(pageable).map(DetalleUsuarioDTO::new);
        return ResponseEntity.ok(pagina);
    }

    @GetMapping("/username/{username}")
    @Operation(summary = "Lee un único usuario por su nombre de usuario")
    public ResponseEntity<DetalleUsuarioDTO> leerUnUsuario(@PathVariable String username) {
        Usuario usuario = (Usuario) repository.findByUsername(username);
        var datosUsuario = new DetalleUsuarioDTO(
                usuario.getId(),
                usuario.getUsername(),
                usuario.getRole(),
                usuario.getNombre(),
                usuario.getApellido(),
                usuario.getEmail(),
                usuario.getEnabled()
        );
        return ResponseEntity.ok(datosUsuario);
    }

    @GetMapping("/id/{id}")
    @Operation(summary = "Lee un único usuario por su nombre de ID")
    public ResponseEntity<DetalleUsuarioDTO> leerUnUsuario(@PathVariable Long id) {
        Usuario usuario = repository.getReferenceById(id);
        var datosUsuario = new DetalleUsuarioDTO(
                usuario.getId(),
                usuario.getUsername(),
                usuario.getRole(),
                usuario.getNombre(),
                usuario.getApellido(),
                usuario.getEmail(),
                usuario.getEnabled()
        );
        return ResponseEntity.ok(datosUsuario);

    }

    @PutMapping("/{username}")
    @Transactional
    @Operation(summary = "Actualiza la contraseña de un usuario, rol, nombre y apellido, correo electrónico y estado")
    public ResponseEntity<DetalleUsuarioDTO> actualizarUsuario(@RequestBody @Valid ActualizarUsuarioDTO actualizarUsuarioDTO, @PathVariable String username) {
        actualizarValidador.forEach(v -> {
            try {
                v.validate(actualizarUsuarioDTO);
            } catch (ValidationException e) {
                throw new RuntimeException(e);
            }
        });

//        actualizarValidador.forEach(v -> v.validate(actualizarUsuarioDTO));

        Usuario usuario = (Usuario) repository.findByUsername(username);

        if (actualizarUsuarioDTO.password() != null) {
            String hashedPassword = passwordEncoder.encode(actualizarUsuarioDTO.password());
            usuario.actualizarUsuarioConPassword(actualizarUsuarioDTO, hashedPassword);
        } else {
            usuario.actualizarUsuario(actualizarUsuarioDTO);
        }

        var datosUsuario = new DetalleUsuarioDTO(
                usuario.getId(),
                usuario.getUsername(),
                usuario.getRole(),
                usuario.getNombre(),
                usuario.getApellido(),
                usuario.getEmail(),
                usuario.getEnabled()
        );

        return ResponseEntity.ok(datosUsuario);
    }

}
