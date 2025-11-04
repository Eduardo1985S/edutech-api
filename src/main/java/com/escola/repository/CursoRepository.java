package com.escola.repository;

import com.escola.model.Curso;
import com.escola.model.Curso.NivelCurso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CursoRepository extends JpaRepository<Curso, Long> {
    List<Curso> findByNomeContainingIgnoreCase(String nome);
    List<Curso> findByNivel(NivelCurso nivel);
}
