package dev.davidcorrales.campusflow.pagos.repository;

import java.util.Optional;
import dev.davidcorrales.campusflow.pagos.model.Suscripcion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SuscripcionRepository extends JpaRepository<Suscripcion, Long> {

    Optional<Suscripcion> findByUsuarioId(Long usuarioId);

    Optional<Suscripcion> findByStripeSubscriptionId(String stripeSubscriptionId);
}
