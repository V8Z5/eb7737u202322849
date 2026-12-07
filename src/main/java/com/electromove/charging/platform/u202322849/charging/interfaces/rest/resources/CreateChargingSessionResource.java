package com.electromove.charging.platform.u202322849.charging.interfaces.rest.resources;

import com.electromove.charging.platform.u202322849.shared.domain.model.valueobjects.EnergyUnit;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public record CreateChargingSessionResource(@NotNull Long stationId, String vehiclePlate,
                                           @NotNull @Valid EnergyInput requestedEnergy,
                                           @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime requestedAt) {
    public record EnergyInput(@NotNull BigDecimal amount, @NotNull EnergyUnit unit) {}
}
