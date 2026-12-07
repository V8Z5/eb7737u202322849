package com.electromove.charging.platform.u202322849.charging.domain.model.aggregates;

import com.electromove.charging.platform.u202322849.charging.domain.model.valueobjects.SessionStatus;
import com.electromove.charging.platform.u202322849.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.electromove.charging.platform.u202322849.shared.domain.model.valueobjects.Energy;
import com.electromove.charging.platform.u202322849.charging.domain.model.events.ChargingSessionCreatedEvent;
import lombok.Getter;

import java.time.Clock;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.regex.Pattern;

@Getter
public final class ChargingSession extends AbstractDomainAggregateRoot<ChargingSession> {
    private static final ZoneId LIMA = ZoneId.of("America/Lima");
    private static final Pattern VEHICLE_PLATE = Pattern.compile("[A-Z]{3}[0-9]{3}");

    private Long id;
    private final long stationId;
    private final String vehiclePlate;
    private final Energy requestedEnergy;
    private final LocalDateTime requestedAt;
    private final SessionStatus sessionStatus = SessionStatus.PENDING;

    public ChargingSession(long stationId, String vehiclePlate, Energy requestedEnergy,
                           LocalDateTime requestedAt, Clock clock) {
        if (stationId <= 0) throw new IllegalArgumentException("session.invalidStationId");
        if (vehiclePlate == null || !VEHICLE_PLATE.matcher(vehiclePlate).matches())
            throw new IllegalArgumentException("session.invalidPlate");
        if (requestedEnergy == null || requestedEnergy.amount().signum() <= 0)
            throw new IllegalArgumentException("session.invalidEnergy");
        if (requestedAt == null || requestedAt.isAfter(LocalDateTime.now(clock.withZone(LIMA))))
            throw new IllegalArgumentException("session.invalidRequestedAt");
        this.stationId = stationId;
        this.vehiclePlate = vehiclePlate;
        this.requestedEnergy = requestedEnergy;
        this.requestedAt = requestedAt;
    }

    public void recordCreation(long generatedId) {
        if (generatedId <= 0) throw new IllegalArgumentException("session.invalidId");
        if (id != null) {
            if (id != generatedId) throw new IllegalStateException("session.idAlreadyAssigned");
            return;
        }
        id = generatedId;
        registerDomainEvent(new ChargingSessionCreatedEvent(stationId, generatedId, requestedEnergy, requestedAt));
    }
}
