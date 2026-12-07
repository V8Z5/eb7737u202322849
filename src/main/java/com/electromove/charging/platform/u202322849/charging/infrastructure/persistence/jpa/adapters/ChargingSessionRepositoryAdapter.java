package com.electromove.charging.platform.u202322849.charging.infrastructure.persistence.jpa.adapters;

import com.electromove.charging.platform.u202322849.charging.domain.model.aggregates.ChargingSession;
import com.electromove.charging.platform.u202322849.charging.domain.repositories.ChargingSessionRepository;
import com.electromove.charging.platform.u202322849.charging.infrastructure.persistence.jpa.entities.ChargingSessionEntity;
import com.electromove.charging.platform.u202322849.charging.infrastructure.persistence.jpa.repositories.ChargingSessionJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class ChargingSessionRepositoryAdapter implements ChargingSessionRepository {
    private final ChargingSessionJpaRepository sessions;

    public long insert(ChargingSession session) {
        var row = new ChargingSessionEntity();
        row.setStationId(session.getStationId());
        row.setVehiclePlate(session.getVehiclePlate());
        row.setRequestedEnergyAmount(session.getRequestedEnergy().amount());
        row.setRequestedEnergyUnit(session.getRequestedEnergy().unit());
        row.setRequestedAt(session.getRequestedAt());
        row.setSessionStatus(session.getSessionStatus());
        return sessions.saveAndFlush(row).getId();
    }
}
