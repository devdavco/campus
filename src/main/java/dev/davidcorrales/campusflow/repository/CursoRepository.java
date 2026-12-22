package dev.davidcorrales.campusflow.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import dev.davidcorrales.campusflow.model.Curso;

public interface CursoRepository extends JpaRepository<Curso, Long> {
}
