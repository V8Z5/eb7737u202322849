package com.electromove.charging.platform.u202322849.charging.application.events;

import com.electromove.charging.platform.u202322849.charging.domain.model.events.ChargingSessionCreatedEvent;
import com.electromove.charging.platform.u202322849.charging.domain.repositories.ChargingStationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ChargingSessionCreatedEventHandler {
    private final ChargingStationRepository stations;

    @EventListener
    public void on(ChargingSessionCreatedEvent event) {
        stations.update(event.stationId(), station -> station.reserve(event.sessionId(), event.requestedEnergy()));
    }
}
