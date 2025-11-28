package com.ms.sp.cursos.services;

import com.ms.sp.cursos.model.Curso;
import com.ms.sp.cursos.model.dto.CursoDto;
import com.ms.sp.cursos.repositories.CursosRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RequiredArgsConstructor
@Slf4j
@Service
public class CursosService {

    private final CursosRepository cursosRepository;

    // Faz a criação de um novo curso
    public Curso createCurso(CursoDto cursoDto) {
        Curso curso = Curso.builder()
                .nome(cursoDto.getNome())
                .descricao(cursoDto.getDescricao())
                .capacidade(cursoDto.getCapacidade())
                .build();

        log.info("Salvando novo curso: {}", curso.getNome());
        try{
            return this.cursosRepository.save(curso);
        }
        catch(Exception e){
            log.error("Erro ao salvar curso: {}", e.getMessage());
            throw new RuntimeException("Erro ao salvar curso");
        }
    }

    // Busca todos os cursos
    public List<Curso> getAllCursos(){
        log.info("Buscando todos os cursos...");
        try{
            return this.cursosRepository.findAll();
        }
        catch(Exception e){
            log.error("Erro ao buscar cursos: {}", e.getMessage());
            throw new RuntimeException("Erro ao buscar cursos");
        }
    }

    // Busca um curso pelo id
    public Optional<Curso> getCursoById(UUID id) {
        log.info("Buscando curso com id: {}", id);
        try{
            return this.cursosRepository.findById(id);
        }
        catch(Exception e){
            log.error("Erro ao buscar curso: {}", e.getMessage());
            throw new RuntimeException("Erro ao buscar curso");
        }
    }

    // Atualiza um curso pelo id
    public Optional<Curso> updateCurso(UUID id, Curso curso) {
        Optional<Curso> cursoOptional = cursosRepository.findById(id);
        if(cursoOptional.isEmpty()){
            log.warn("Curso com id {} nao existe!", id);
            return Optional.empty();
        }
        Curso cursoToUpdate = cursoOptional.get();
        cursoToUpdate.setNome(curso.getNome());
        cursoToUpdate.setDescricao(curso.getDescricao());
        cursoToUpdate.setCapacidade(curso.getCapacidade());
        log.info("Atualizando curso com id: {}", id);

        try{
            return Optional.of(this.cursosRepository.save(cursoToUpdate));
        }
        catch(Exception e){
            log.error("Erro ao atualizar curso: {}", e.getMessage());
            throw new RuntimeException("Erro ao atualizar curso");
        }
    }

    // Deleta um curso pelo id
    public Boolean deleteCurso(UUID id) {
        Optional<Curso> cursoOptional = cursosRepository.findById(id);
        if(cursoOptional.isEmpty()){
            log.warn("Curso com id {} nao existe!", id);
            return false;
        }
        log.info("Deletando curso com id: {}", id);
        try{
            this.cursosRepository.deleteById(id);
            return true;
        }
        catch(Exception e){
            log.error("Erro ao deletar curso: {}", e.getMessage());
            throw new RuntimeException("Erro ao deletar curso");
        }
    }


}
