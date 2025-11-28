package com.ms.sp.matriculas.application.port.in;

import com.ms.sp.matriculas.domain.model.Matricula;

import java.util.List;

public interface MatriculasPortIn {

    void saveMatricula(Matricula matricula);

    List<Matricula> findAllMatriculas();

    Matricula findMatriculaById(String id);

    Boolean deleteMatriculaById(String id);

    Matricula updateMatricula(Matricula matricula, String id);

    boolean existsAluno(String cursoId, String alunoId);

    Integer countMatriculasByCursoId(String cursoId);
}
