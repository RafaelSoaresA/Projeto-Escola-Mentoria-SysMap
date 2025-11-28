package com.ms.sp.usuarios.services;

import com.ms.sp.usuarios.model.Usuario;
import com.ms.sp.usuarios.model.dto.UsuarioDto;
import com.ms.sp.usuarios.repositories.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RequiredArgsConstructor
@Slf4j
@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public Usuario createUsuario(UsuarioDto usuarioDto) {

        String tipo = usuarioDto.getTipo();
        if (tipo == null || (!tipo.equalsIgnoreCase("aluno") && !tipo.equalsIgnoreCase("professor"))) {
            log.error("Tipo de usuario invalido: {}. Deve ser 'aluno' ou 'professor'", tipo);
            throw new IllegalArgumentException("Tipo de usuario invalido. Deve ser 'aluno' ou 'professor'");
        }

        Usuario usuario = Usuario.builder()
                .nome(usuarioDto.getNome())
                .tipo(usuarioDto.getTipo())
                .build();

        log.info("Salvando novo usuario: {}", usuario.getNome());
        try{
            return this.usuarioRepository.save(usuario);
        }
        catch(Exception e){
            log.error("Erro ao salvar usuario: {}", e.getMessage());
            throw new RuntimeException("Erro ao salvar usuario");
        }
    }

    public List<Usuario> getAllUsuarios() {
        log.info("Buscando todos os usuarios...");
        try{
            return this.usuarioRepository.findAll();
        }
        catch(Exception e){
            log.error("Erro ao buscar usuarios: {}", e.getMessage());
            throw new RuntimeException("Erro ao buscar usuarios");
        }
    }

    public Optional<Usuario> findUsuarioById(UUID id) {
        log.info("Buscando usuario com id: {}", id);
        try{
            return this.usuarioRepository.findById(id);
        }
        catch(Exception e){
            log.error("Erro ao buscar usuario: {}", e.getMessage());
            throw new RuntimeException("Erro ao buscar usuario");
        }
    }

    public Optional<Usuario> updateUsuario(UUID id, Usuario usuario) {
        Optional<Usuario> usuarioOptional = usuarioRepository.findById(id);
        if(usuarioOptional.isEmpty()){
            log.warn("Usuario com id: {} nao encontrado para atualizacao", id);
            return Optional.empty();
        }
        Usuario usuarioToUpdate = usuarioOptional.get();
        usuarioToUpdate.setNome(usuario.getNome());
        usuarioToUpdate.setTipo(usuario.getTipo());
        log.info("Atualizando usuario com id: {}", id);

        try{
            return Optional.of(this.usuarioRepository.save(usuarioToUpdate));
        }
        catch(Exception e){
            log.error("Erro ao atualizar usuario: {}", e.getMessage());
            throw new RuntimeException("Erro ao atualizar usuario");
        }
    }

    public Boolean deleteUsuario(UUID id) {
        Optional<Usuario> usuarioOptional = usuarioRepository.findById(id);
        if(usuarioOptional.isEmpty()){
            log.warn("Usuario com id: {} nao existe!", id);
            return false;
        }
        log.info("Deletando usuario com id: {}", id);
        try{
            this.usuarioRepository.deleteById(id);
            return true;
        }
        catch(Exception e){
            log.error("Erro ao deletar usuario: {}", e.getMessage());
            throw new RuntimeException("Erro ao deletar usuario");
        }
    }
}
