package com.electromove.charging.platform.u202322849.charging.application.commands;

import com.electromove.charging.platform.u202322849.shared.domain.model.valueobjects.Energy;
import java.time.LocalDateTime;

public record CreateChargingSessionCommand(long stationId, String vehiclePlate, Energy requestedEnergy,
                                          LocalDateTime requestedAt) {}
