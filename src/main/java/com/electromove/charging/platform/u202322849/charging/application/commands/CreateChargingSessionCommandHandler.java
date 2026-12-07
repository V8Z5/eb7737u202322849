package com.electromove.charging.platform.u202322849.charging.application.commands;

import com.electromove.charging.platform.u202322849.charging.domain.model.aggregates.ChargingSession;
import com.electromove.charging.platform.u202322849.charging.domain.repositories.ChargingSessionRepository;
import com.electromove.charging.platform.u202322849.charging.domain.repositories.ChargingStationRepository;
import com.electromove.charging.platform.u202322849.shared.application.result.Result;
import com.electromove.charging.platform.u202322849.shared.infrastructure.events.DomainEventPublisher;
import java.time.Clock;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CreateChargingSessionCommandHandler {
    private final ChargingSessionRepository sessions;
    private final ChargingStationRepository stations;
    private final DomainEventPublisher events;
    private final Clock clock;

    @Transactional
    public Result<ChargingSession, String> handle(CreateChargingSessionCommand command) {
        var session = new ChargingSession(command.stationId(), command.vehiclePlate(),
                command.requestedEnergy(), command.requestedAt(), clock);
        var station = stations.findById(command.stationId());
        if (station.isEmpty()) return Result.failure("station.notFound");
        station.get().validateReservation(command.requestedEnergy());
        session.recordCreation(sessions.insert(session));
        events.publishAndClearEvents(session);
        return Result.success(session);
    }
}
