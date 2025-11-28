package com.ms.sp.matriculas.application.port.out;

import com.ms.sp.matriculas.domain.model.Matricula;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MatriculasRepositoryPortOut extends MongoRepository<Matricula, String> {
    boolean existsByCursoIdAndAlunoId(String cursoId, String alunoId);
    Integer countByCursoId(String cursoId);
}
