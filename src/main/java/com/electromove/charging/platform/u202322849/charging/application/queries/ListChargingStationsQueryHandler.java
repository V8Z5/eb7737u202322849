package com.electromove.charging.platform.u202322849.charging.application.queries;

import com.electromove.charging.platform.u202322849.charging.domain.model.aggregates.ChargingStation;
import com.electromove.charging.platform.u202322849.charging.domain.repositories.ChargingStationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ListChargingStationsQueryHandler {
    private final ChargingStationRepository stations;

    @Transactional(readOnly = true)
    public List<ChargingStation> handle() {
        return stations.findAll();
    }
}
