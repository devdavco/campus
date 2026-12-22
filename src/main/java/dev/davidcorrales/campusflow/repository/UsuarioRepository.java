package dev.davidcorrales.campusflow.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import dev.davidcorrales.campusflow.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}
