package dev.davidcorrales.campusflow.service;

import java.util.List;
import java.util.stream.Collectors;

import dev.davidcorrales.campusflow.common.exception.ResourceNotFoundException;
import dev.davidcorrales.campusflow.dto.CrearCursoRequest;
import dev.davidcorrales.campusflow.dto.CursoResponse;
import dev.davidcorrales.campusflow.mapper.CursoMapper;
import dev.davidcorrales.campusflow.model.Usuario;
import dev.davidcorrales.campusflow.repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import dev.davidcorrales.campusflow.model.Curso;
import dev.davidcorrales.campusflow.repository.CursoRepository;

@Service
@Transactional
public class CursoService {

    private final CursoRepository cursoRepository;
    private final UsuarioRepository usuarioRepository;

    public CursoService(CursoRepository cursoRepository, UsuarioRepository usuarioRepository) {
        this.cursoRepository = cursoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public CursoResponse crear(CrearCursoRequest request) {
        Usuario instructor = usuarioRepository.findById(request.getInstructorId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "No existe un usuario con id " + request.getInstructorId()));

        Curso curso = new Curso();
        curso.setNombre(request.getNombre());
        curso.setInstructor(instructor);

        Curso guardado = cursoRepository.save(curso);
        return CursoMapper.toResponse(guardado);
    }

    public List<CursoResponse> listarCursos() {
        return cursoRepository.findAll()
                .stream()
                .map(CursoMapper::toResponse)
                .collect(Collectors.toList());
    }

    public CursoResponse inscribirEstudiante(Long cursoId, Long estudianteId) {
        Curso curso = cursoRepository.findById(cursoId)
                .orElseThrow(() -> new ResourceNotFoundException("No existe un curso con id " + cursoId));

        Usuario estudiante = usuarioRepository.findById(estudianteId)
                .orElseThrow(() -> new ResourceNotFoundException("No existe un usuario con id " + estudianteId));

        curso.getEstudiantes().add(estudiante);
        Curso actualizado = cursoRepository.save(curso);
        return CursoMapper.toResponse(actualizado);
    }
}