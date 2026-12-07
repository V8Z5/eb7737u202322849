package com.electromove.charging.platform.u202322849.charging.domain.model.events;

import com.electromove.charging.platform.u202322849.shared.domain.model.valueobjects.Energy;
import java.time.LocalDateTime;

public record ChargingSessionCreatedEvent(long stationId, long sessionId,
                                         Energy requestedEnergy, LocalDateTime requestedAt) {}
