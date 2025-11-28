package com.ms.sp.usuarios.controllers;

import com.ms.sp.usuarios.model.Usuario;
import com.ms.sp.usuarios.model.dto.UsuarioDto;
import com.ms.sp.usuarios.services.UsuarioService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RequiredArgsConstructor
@Slf4j
@RestController
@RequestMapping("/usuarios")
public class UsuariosController {

    private final UsuarioService usuarioService;

    @GetMapping("/get/{id}")
    public ResponseEntity<UsuarioDto> getUsuario(@PathVariable UUID id) {
        log.info("Buscando usuario com id: {}", id);
        Optional<Usuario> usuarioById = usuarioService.findUsuarioById(id);
        var usuario = UsuarioDto.builder()
                .id(usuarioById.get().getId())
                .nome(usuarioById.get().getNome())
                .tipo(usuarioById.get().getTipo())
                .build();
        return ResponseEntity.ok().body(usuario);
    }

    @GetMapping("/list")
    public ResponseEntity<List<Usuario>> getUsuarios() {
        log.info("Buscando todos os usuarios");
        List<Usuario> usuarios = usuarioService.getAllUsuarios();
        return ResponseEntity.ok(usuarios);
    }

    @PostMapping("/create")
    public ResponseEntity<Usuario> createUsuario(@RequestBody UsuarioDto usuario) {
        log.info("Criando novo usuario: {}", usuario.getNome());
        return ResponseEntity.status(HttpStatus.CREATED).body(usuarioService.createUsuario(usuario));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Optional<Usuario>> updateUsuario(@PathVariable UUID id, @RequestBody Usuario usuario) {
        log.info("Atualizando usuario com id: {}", id);
        return ResponseEntity.ok().body(usuarioService.updateUsuario(id, usuario));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Boolean> deleteUsuario(@PathVariable UUID id) {
        log.info("Deletando usuario com id: {}", id);
        return ResponseEntity.ok().body(usuarioService.deleteUsuario(id));
    }
}
