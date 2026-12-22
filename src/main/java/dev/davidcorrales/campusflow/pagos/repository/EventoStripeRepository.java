package dev.davidcorrales.campusflow.pagos.repository;

import dev.davidcorrales.campusflow.pagos.model.EventoStripe;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventoStripeRepository extends JpaRepository<EventoStripe, Long> {

    boolean existsByStripeEventId(String stripeEventId);
}
