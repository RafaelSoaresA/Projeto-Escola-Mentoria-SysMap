package com.ms.sp.reserva.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MatriculaEvent {
    private String cursoId;
    private String cursoNome;
    private String alunoId;
    private String alunoNome;
    private String professorId;
    private String professorNome;
}
