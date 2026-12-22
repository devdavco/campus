package dev.davidcorrales.campusflow.controller;

import java.util.List;

import dev.davidcorrales.campusflow.dto.CrearCursoRequest;
import dev.davidcorrales.campusflow.dto.CursoResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import dev.davidcorrales.campusflow.model.Curso;
import dev.davidcorrales.campusflow.service.CursoService;

@RestController
@RequestMapping("/api/cursos")
public class CursoController {

    private final CursoService cursoService;

    public CursoController(CursoService cursoService) {
        this.cursoService = cursoService;
    }

    @PostMapping
    public ResponseEntity<CursoResponse> crear(@Valid @RequestBody CrearCursoRequest request) {
        CursoResponse response = cursoService.crear(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public List<CursoResponse> listar() {
        return cursoService.listarCursos();
    }

    @PostMapping("/{cursoId}/estudiantes/{estudianteId}")
    public CursoResponse inscribirEstudiante(@PathVariable Long cursoId, @PathVariable Long estudianteId) {
        return cursoService.inscribirEstudiante(cursoId, estudianteId);
    }
}