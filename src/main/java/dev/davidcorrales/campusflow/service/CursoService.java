package dev.davidcorrales.campusflow.service;

import java.util.List;

import org.springframework.stereotype.Service;

import dev.davidcorrales.campusflow.model.Curso;
import dev.davidcorrales.campusflow.repository.CursoRepository;

@Service
public class CursoService {

    private final CursoRepository cursoRepository;

    public CursoService(CursoRepository cursoRepository) {
        this.cursoRepository = cursoRepository;
    }

    public List<Curso> listarCursos() {
        return cursoRepository.findAll();
    }
}
