package com.ms.sp.cursos.repositories;

import com.ms.sp.cursos.model.Curso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface CursosRepository extends JpaRepository<Curso, UUID> {
    Optional<Curso> findById(UUID id);
}
