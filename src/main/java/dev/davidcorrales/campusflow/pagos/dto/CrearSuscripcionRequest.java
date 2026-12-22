package dev.davidcorrales.campusflow.pagos.dto;

import dev.davidcorrales.campusflow.pagos.model.PlanSuscripcion;
import jakarta.validation.constraints.NotNull;

public class CrearSuscripcionRequest {

    @NotNull
    private PlanSuscripcion plan;

    public PlanSuscripcion getPlan() {
        return plan;
    }

    public void setPlan(PlanSuscripcion plan) {
        this.plan = plan;
    }

}
