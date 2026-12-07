package com.electromove.charging.platform.u202322849.charging.domain.repositories;

import com.electromove.charging.platform.u202322849.charging.domain.model.aggregates.ChargingSession;

public interface ChargingSessionRepository {
    long insert(ChargingSession session);
}
