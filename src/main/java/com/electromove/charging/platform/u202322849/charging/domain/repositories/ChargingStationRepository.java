package com.electromove.charging.platform.u202322849.charging.domain.repositories;

import com.electromove.charging.platform.u202322849.charging.domain.model.aggregates.ChargingStation;

import java.util.List;

public interface ChargingStationRepository {
    List<ChargingStation> findAll();
}
