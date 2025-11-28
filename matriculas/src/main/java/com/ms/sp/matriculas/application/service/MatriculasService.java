package com.ms.sp.matriculas.application.service;

import com.ms.sp.matriculas.application.port.in.MatriculasPortIn;
import com.ms.sp.matriculas.application.port.out.MatriculasRepositoryPortOut;
import com.ms.sp.matriculas.domain.model.Matricula;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Slf4j
@Service
public class MatriculasService implements MatriculasPortIn {

    private final MatriculasRepositoryPortOut matriculasRepositoryPortOut;

    public void saveMatricula(Matricula matricula) {
        log.info("Registrando matricula: {}", matricula);
        matriculasRepositoryPortOut.save(matricula);
    }

    public List<Matricula> findAllMatriculas() {
        log.info("Buscando todas as matriculas");
        return matriculasRepositoryPortOut.findAll();
    }

    public Matricula findMatriculaById(String id) {
        log.info("Buscando matricula com id: {}", id);
        return matriculasRepositoryPortOut.findById(id).orElse(null);
    }

    public Boolean deleteMatriculaById(String id) {
        if(!matriculasRepositoryPortOut.findById(id).isPresent()){
            log.error("Matricula com id: {} nao encontrada para delecao", id);
            return false;
        }
        log.info("Deletando matricula com id: {}", id);
        try {
            this.matriculasRepositoryPortOut.deleteById(id);
            return true;
        }catch (Exception e){
            log.error("Erro ao deletar matricula com id: {}. Erro: {}", id, e.getMessage());
            throw new RuntimeException("Erro ao deletar matricula");
        }
    }

    public Matricula updateMatricula(Matricula matricula, String id) {
        log.info("Atualizando matricula com id: {}", id);
        Matricula existingMatricula = matriculasRepositoryPortOut.findById(id).orElse(null);
        if (existingMatricula != null) {
            existingMatricula.setAlunoId(matricula.getAlunoId());
            existingMatricula.setCursoId(matricula.getCursoId());
            existingMatricula.setAlunoNome(matricula.getAlunoNome());
            existingMatricula.setCursoNome(matricula.getCursoNome());
            existingMatricula.setProfessorId(matricula.getProfessorId());
            existingMatricula.setProfessorNome(matricula.getProfessorNome());
            return matriculasRepositoryPortOut.save(existingMatricula);
        } else {
            log.error("Matricula com id: {} nao encontrada para atualizacao", id);
            return null;
        }
    }

    public boolean existsAluno(String cursoId,String alunoId){
        log.info("Verificando existencia de matricula para alunoId: {} no cursoId: {}", alunoId, cursoId);
        return matriculasRepositoryPortOut.existsByCursoIdAndAlunoId(cursoId, alunoId);
    }

    public Integer countMatriculasByCursoId(String cursoId){
        log.info("Contando matriculas para o cursoId: {}", cursoId);
        return matriculasRepositoryPortOut.countByCursoId(cursoId);
    }
}
