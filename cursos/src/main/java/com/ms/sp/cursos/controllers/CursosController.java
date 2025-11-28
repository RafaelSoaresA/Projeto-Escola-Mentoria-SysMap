package com.ms.sp.cursos.controllers;

import com.ms.sp.cursos.model.Curso;
import com.ms.sp.cursos.model.dto.CursoDto;
import com.ms.sp.cursos.services.CursosService;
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
@RequestMapping("/cursos")
public class CursosController {

    private final CursosService cursosService;

    @GetMapping("/get/{id}")
    public ResponseEntity<CursoDto> getCurso(@PathVariable UUID id){
        log.info("Buscando curso com id: {}", id);
        Optional<Curso> cursoById = cursosService.getCursoById(id);
        var curso = CursoDto.builder()
                .id(cursoById.get().getId())
                .nome(cursoById.get().getNome())
                .capacidade(cursoById.get().getCapacidade())
                .descricao(cursoById.get().getDescricao())
                .build();
        return ResponseEntity.ok().body(curso);
    }

    @GetMapping("/list")
    public ResponseEntity<List<Curso>> getCursos(){
        log.info("Buscando todos os cursos");
        List<Curso> cursos = cursosService.getAllCursos();
        return ResponseEntity.ok(cursos);
    }

    @PostMapping("/create")
    public ResponseEntity<Curso> createCurso(@RequestBody CursoDto curso){
        log.info("Criando novo curso: {}", curso.getNome());
        return ResponseEntity.status(HttpStatus.CREATED).body(cursosService.createCurso(curso));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Optional<Curso>> updateCurso(@PathVariable UUID id, @RequestBody Curso curso){
        log.info("Atualizando curso com id: {}", id);
        return ResponseEntity.ok().body(cursosService.updateCurso(id, curso));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Boolean> deleteCurso(@PathVariable UUID id){
        log.info("Deletando curso com id: {}", id);
        return ResponseEntity.ok().body(cursosService.deleteCurso(id));
    }
}
