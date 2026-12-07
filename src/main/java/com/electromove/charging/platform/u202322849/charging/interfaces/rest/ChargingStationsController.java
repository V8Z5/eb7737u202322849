package com.electromove.charging.platform.u202322849.charging.interfaces.rest;

import com.electromove.charging.platform.u202322849.charging.application.queries.ListChargingStationsQueryHandler;
import com.electromove.charging.platform.u202322849.charging.interfaces.rest.resources.ChargingStationResource;
import com.electromove.charging.platform.u202322849.charging.interfaces.rest.transform.ChargingStationResourceAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ChargingStationsController {
    private final ListChargingStationsQueryHandler listStations;

    @Operation(summary = "List charging stations",
            responses = @ApiResponse(responseCode = "200", description = "Stations and their current availability"))
    @GetMapping(value = "/api/v1/charging-stations", produces = "application/json")
    public List<ChargingStationResource> list() {
        return listStations.handle().stream().map(ChargingStationResourceAssembler::toResource).toList();
    }
}
