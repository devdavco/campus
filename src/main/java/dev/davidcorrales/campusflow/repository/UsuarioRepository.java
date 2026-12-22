package dev.davidcorrales.campusflow.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import dev.davidcorrales.campusflow.model.Usuario;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByEmail(String email);
}
