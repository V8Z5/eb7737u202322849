package com.electromove.charging.platform.u202322849.charging.infrastructure.persistence.jpa.seed;

import com.electromove.charging.platform.u202322849.charging.infrastructure.persistence.jpa.entities.ChargingStationEntity;
import com.electromove.charging.platform.u202322849.charging.infrastructure.persistence.jpa.repositories.ChargingStationJpaRepository;
import com.electromove.charging.platform.u202322849.shared.domain.model.valueobjects.EnergyUnit;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Component
@RequiredArgsConstructor
public class ChargingStationSeeder {
    private final ChargingStationJpaRepository stations;

    @EventListener(ApplicationReadyEvent.class)
    @Transactional
    public void seed() {
        if (stations.count() != 0) return;
        stations.saveAll(List.of(
                station("EM-200001", "LIM01", "80.00", EnergyUnit.KWH),
                station("EM-200002", "LIM02", "120000.00", EnergyUnit.WH),
                station("EM-200003", "LIM03", "0.00", EnergyUnit.KWH),
                station("EM-200004", "LIM04", "65.50", EnergyUnit.KWH)
        ));
    }

    private ChargingStationEntity station(String code, String location, String amount, EnergyUnit unit) {
        var station = new ChargingStationEntity();
        station.setStationCode(code);
        station.setLocationCode(location);
        station.setAvailableEnergyAmount(new BigDecimal(amount));
        station.setAvailableEnergyUnit(unit);
        return station;
    }
}
