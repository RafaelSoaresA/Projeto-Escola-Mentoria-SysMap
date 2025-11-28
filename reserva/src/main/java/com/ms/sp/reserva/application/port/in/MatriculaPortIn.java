package com.ms.sp.reserva.application.port.in;

public interface MatriculaPortIn {

    boolean existeAlunoMatriculado(String cursoId, String alunoId);

    Integer quantidadeAlunosMatriculados(String cursoId);
}
