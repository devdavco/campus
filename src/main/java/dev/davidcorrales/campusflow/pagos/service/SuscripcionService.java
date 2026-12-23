package dev.davidcorrales.campusflow.pagos.service;

import java.time.LocalDateTime;
import dev.davidcorrales.campusflow.common.exception.ResourceNotFoundException;
import dev.davidcorrales.campusflow.pagos.model.EstadoSuscripcion;
import dev.davidcorrales.campusflow.pagos.model.PlanSuscripcion;
import dev.davidcorrales.campusflow.pagos.model.Suscripcion;
import dev.davidcorrales.campusflow.pagos.repository.SuscripcionRepository;
import dev.davidcorrales.campusflow.model.Usuario;
import dev.davidcorrales.campusflow.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

@Service
public class SuscripcionService {

    private final SuscripcionRepository suscripcionRepository;
    private final UsuarioRepository usuarioRepository;

    public SuscripcionService(SuscripcionRepository suscripcionRepository,
                              UsuarioRepository usuarioRepository) {
        this.suscripcionRepository = suscripcionRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public void activar(Long usuarioId, PlanSuscripcion plan,
                        String customerId, String subscriptionId) {
        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Usuario no encontrado"));

        Suscripcion suscripcion = suscripcionRepository
                .findByUsuarioId(usuarioId)
                .orElse(new Suscripcion());

        suscripcion.setUsuario(usuario);
        suscripcion.setPlan(plan);
        suscripcion.setEstado(EstadoSuscripcion.ACTIVA);
        suscripcion.setStripeCustomerId(customerId);
        suscripcion.setStripeSubscriptionId(subscriptionId);
        suscripcion.setFechaInicio(LocalDateTime.now());

        suscripcionRepository.save(suscripcion);
    }

    public void cancelar(String stripeSubscriptionId) {
        Suscripcion suscripcion = suscripcionRepository
                .findByStripeSubscriptionId(stripeSubscriptionId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "No existe una suscripción con id de Stripe " + stripeSubscriptionId));

        suscripcion.setEstado(EstadoSuscripcion.CANCELADA);
        suscripcionRepository.save(suscripcion);
    }
}