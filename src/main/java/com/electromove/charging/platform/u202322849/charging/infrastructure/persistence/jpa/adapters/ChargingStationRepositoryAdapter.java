package com.electromove.charging.platform.u202322849.charging.infrastructure.persistence.jpa.adapters;

import com.electromove.charging.platform.u202322849.charging.domain.model.aggregates.ChargingStation;
import com.electromove.charging.platform.u202322849.charging.domain.repositories.ChargingStationRepository;
import com.electromove.charging.platform.u202322849.charging.infrastructure.persistence.jpa.repositories.ChargingStationJpaRepository;
import com.electromove.charging.platform.u202322849.shared.domain.model.valueobjects.Energy;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class ChargingStationRepositoryAdapter implements ChargingStationRepository {
    private final ChargingStationJpaRepository stations;

    @Override
    public List<ChargingStation> findAll() {
        return stations.findAll(Sort.by("id")).stream()
                .map(row -> new ChargingStation(row.getId(), row.getStationCode(), row.getLocationCode(),
                        new Energy(row.getAvailableEnergyAmount(), row.getAvailableEnergyUnit()), row.getActiveSessionId()))
                .toList();
    }
}
