package com.electromove.charging.platform.u202322849.charging.interfaces.rest.resources;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDateTime;

public record ChargingSessionResource(long id, long stationId, String vehiclePlate,
                                      ChargingStationResource.EnergyResource requestedEnergy,
                                      String sessionStatus,
                                      @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime requestedAt) {}
