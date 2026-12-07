package com.electromove.charging.platform.u202322849.charging.domain.repositories;

import com.electromove.charging.platform.u202322849.charging.domain.model.aggregates.ChargingStation;

import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;

public interface ChargingStationRepository {
    Optional<ChargingStation> findById(long id);
    void update(long id, Consumer<ChargingStation> change);
    List<ChargingStation> findAll();
}
