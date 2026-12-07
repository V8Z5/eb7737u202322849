package com.electromove.charging.platform.u202322849.charging.interfaces.rest.transform;

import com.electromove.charging.platform.u202322849.charging.domain.model.aggregates.ChargingStation;
import com.electromove.charging.platform.u202322849.charging.interfaces.rest.resources.ChargingStationResource;

public final class ChargingStationResourceAssembler {
    private ChargingStationResourceAssembler() {}

    public static ChargingStationResource toResource(ChargingStation station) {
        var energy = station.getAvailableEnergy();
        return new ChargingStationResource(station.getId(), station.getStationCode(), station.getLocationCode(),
                new ChargingStationResource.EnergyResource(energy.amount(), energy.unit().name()),
                station.getActiveSessionId(), station.getStationStatus().name());
    }
}
