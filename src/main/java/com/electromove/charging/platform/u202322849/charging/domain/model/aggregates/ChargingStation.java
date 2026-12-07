package com.electromove.charging.platform.u202322849.charging.domain.model.aggregates;

import com.electromove.charging.platform.u202322849.charging.domain.model.valueobjects.StationStatus;
import com.electromove.charging.platform.u202322849.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.electromove.charging.platform.u202322849.shared.domain.model.valueobjects.Energy;

public final class ChargingStation extends AbstractDomainAggregateRoot<ChargingStation> {
    private final Long id;
    private final String stationCode;
    private final String locationCode;
    private Energy availableEnergy;
    private Long activeSessionId;

    public ChargingStation(String stationCode, String locationCode, Energy availableEnergy) {
        this(null, stationCode, locationCode, availableEnergy, null);
    }

    public ChargingStation(Long id, String stationCode, String locationCode,
                           Energy availableEnergy, Long activeSessionId) {
        if (id != null && id <= 0) throw new IllegalArgumentException("station.invalidId");
        if (stationCode == null || !stationCode.matches("EM-[0-9]{6}"))
            throw new IllegalArgumentException("station.invalidCode");
        if (locationCode == null || locationCode.isBlank())
            throw new IllegalArgumentException("station.invalidLocation");
        if (availableEnergy == null) throw new IllegalArgumentException("energy.invalid");
        if (activeSessionId != null && activeSessionId <= 0)
            throw new IllegalArgumentException("session.invalidId");
        this.id = id;
        this.stationCode = stationCode;
        this.locationCode = locationCode;
        this.availableEnergy = availableEnergy;
        this.activeSessionId = activeSessionId;
    }

    public Long getId() { return id; }
    public String getStationCode() { return stationCode; }
    public String getLocationCode() { return locationCode; }
    public Energy getAvailableEnergy() { return availableEnergy; }
    public Long getActiveSessionId() { return activeSessionId; }

    public StationStatus getStationStatus() {
        return activeSessionId == null && availableEnergy.amount().signum() > 0
                ? StationStatus.AVAILABLE : StationStatus.UNAVAILABLE;
    }

    public boolean isEligibleForCharging() {
        return getStationStatus() == StationStatus.AVAILABLE;
    }

    public void validateReservation(Energy requested) {
        remainingAfter(requested);
    }

    private Energy remainingAfter(Energy requested) {
        if (!isEligibleForCharging()) throw new IllegalStateException("station.unavailable");
        if (requested == null || requested.amount().signum() <= 0)
            throw new IllegalArgumentException("energy.invalid");
        return availableEnergy.subtract(requested);
    }

    public void reserve(long sessionId, Energy requested) {
        if (sessionId <= 0) throw new IllegalArgumentException("session.invalidId");
        if (activeSessionId != null && activeSessionId == sessionId) return;
        availableEnergy = remainingAfter(requested);
        activeSessionId = sessionId;
    }
}
