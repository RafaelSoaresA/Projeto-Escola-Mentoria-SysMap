package com.ms.sp.matriculas.infrastructure.port.in.web;

import com.ms.sp.matriculas.application.port.in.MatriculasPortIn;
import com.ms.sp.matriculas.domain.model.Matricula;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@Slf4j
@RestController
@RequestMapping("/matriculas")
public class MatriculasControllerAdapter {

    private final MatriculasPortIn matriculasService;

    @GetMapping("/list")
    public ResponseEntity<List<Matricula>> findAll() {
        log.info("Recebendo requisicao para buscar todas as matriculas");
        List<Matricula> matriculas = matriculasService.findAllMatriculas();
        return ResponseEntity.ok(matriculas);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Matricula> findById(@PathVariable String id) {
        log.info("Recebendo requisicao para buscar matricula com id: {}", id);
        Matricula matricula = matriculasService.findMatriculaById(id);
        return ResponseEntity.ok(matricula);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable String id) {
        log.info("Recebendo requisicao para deletar matricula com id: {}", id);
        matriculasService.deleteMatriculaById(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Matricula> updateMatricula(@PathVariable String id, @RequestBody Matricula matricula) {
        log.info("Recebendo requisicao para atualizar matricula com id: {}", id);
        Matricula updatedMatricula = matriculasService.updateMatricula(matricula, id);
        return ResponseEntity.ok(updatedMatricula);
    }

    @GetMapping("/exists/aluno")
    public boolean existsAlunoMatricula(@RequestParam String alunoId, @RequestParam String cursoId) {
        return matriculasService.existsAluno(alunoId, cursoId);
    }

    @GetMapping("/count-capacity")
    public Integer verifyCourseCapacity(@RequestParam String cursoId) {
        return matriculasService.countMatriculasByCursoId(cursoId);
    }
}
