package com.electromove.charging.platform.u202322849.charging.infrastructure.persistence.jpa.adapters;

import com.electromove.charging.platform.u202322849.charging.domain.model.aggregates.ChargingStation;
import com.electromove.charging.platform.u202322849.charging.domain.repositories.ChargingStationRepository;
import com.electromove.charging.platform.u202322849.charging.infrastructure.persistence.jpa.repositories.ChargingStationJpaRepository;
import com.electromove.charging.platform.u202322849.shared.domain.model.valueobjects.Energy;
import com.electromove.charging.platform.u202322849.charging.infrastructure.persistence.jpa.entities.ChargingStationEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.NoSuchElementException;
import java.util.function.Consumer;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Repository
@RequiredArgsConstructor
public class ChargingStationRepositoryAdapter implements ChargingStationRepository {
    private final ChargingStationJpaRepository stations;

    @Override
    public List<ChargingStation> findAll() {
        return stations.findAll(Sort.by("id")).stream()
                .map(this::toDomain).toList();
    }

    public Optional<ChargingStation> findById(long id) {
        return stations.findById(id).map(this::toDomain);
    }

    @Transactional(propagation = Propagation.MANDATORY)
    public void update(long id, Consumer<ChargingStation> change) {
        var row = stations.findById(id).orElseThrow(() -> new NoSuchElementException("station.notFound"));
        var station = toDomain(row);
        change.accept(station);
        row.setAvailableEnergyAmount(station.getAvailableEnergy().amount());
        row.setActiveSessionId(station.getActiveSessionId());
        stations.flush();
    }

    private ChargingStation toDomain(ChargingStationEntity row) {
        return new ChargingStation(row.getId(), row.getStationCode(), row.getLocationCode(),
                new Energy(row.getAvailableEnergyAmount(), row.getAvailableEnergyUnit()), row.getActiveSessionId());
    }
}
