package com.electromove.charging.platform.u202322849.charging.interfaces.rest.transform;

import com.electromove.charging.platform.u202322849.charging.application.commands.CreateChargingSessionCommand;
import com.electromove.charging.platform.u202322849.charging.domain.model.aggregates.ChargingSession;
import com.electromove.charging.platform.u202322849.charging.interfaces.rest.resources.ChargingSessionResource;
import com.electromove.charging.platform.u202322849.charging.interfaces.rest.resources.ChargingStationResource.EnergyResource;
import com.electromove.charging.platform.u202322849.charging.interfaces.rest.resources.CreateChargingSessionResource;
import com.electromove.charging.platform.u202322849.shared.domain.model.valueobjects.Energy;

public final class ChargingSessionAssembler {
    private ChargingSessionAssembler() {}

    public static CreateChargingSessionCommand toCommand(CreateChargingSessionResource input) {
        var energy = input.requestedEnergy();
        return new CreateChargingSessionCommand(input.stationId(), input.vehiclePlate(),
                new Energy(energy.amount(), energy.unit()), input.requestedAt());
    }

    public static ChargingSessionResource toResource(ChargingSession session) {
        var energy = session.getRequestedEnergy();
        return new ChargingSessionResource(session.getId(), session.getStationId(), session.getVehiclePlate(),
                new EnergyResource(energy.amount(), energy.unit().name()), session.getSessionStatus().name(),
                session.getRequestedAt());
    }
}
