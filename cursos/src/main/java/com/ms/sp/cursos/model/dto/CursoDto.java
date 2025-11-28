package com.ms.sp.cursos.model.dto;

import lombok.*;

import java.util.UUID;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CursoDto {
    private UUID id;
    private String nome;
    private String descricao;
    private int capacidade;
}
