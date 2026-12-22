package dev.davidcorrales.campusflow.service;

import java.util.List;

import org.springframework.stereotype.Service;

import dev.davidcorrales.campusflow.model.Usuario;
import dev.davidcorrales.campusflow.repository.UsuarioRepository;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public List<Usuario> listarUsuarios() {
        return usuarioRepository.findAll();
    }
}
