package com.ms.sp.matriculas.domain.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;
import org.springframework.data.mongodb.core.mapping.Document;

@Getter
@Setter
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@AllArgsConstructor
@NoArgsConstructor
@Entity
@ToString
@Document(collection = "matriculas")
public class Matricula {

    @Id
    private String id;

    private String cursoId;
    private String cursoNome;
    private String alunoId;
    private String alunoNome;
    private String professorId;
    private String professorNome;
}
