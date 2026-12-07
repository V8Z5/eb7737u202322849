package com.electromove.charging.platform.u202322849.charging.interfaces.rest.resources;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.math.BigDecimal;

public record ChargingStationResource(long id, String stationCode, String locationCode,
                                      EnergyResource availableEnergy,
                                      @JsonInclude(JsonInclude.Include.ALWAYS) Long activeSessionId,
                                      String stationStatus) {
    public record EnergyResource(BigDecimal amount, String unit) {}
}
