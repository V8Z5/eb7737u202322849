package com.electromove.charging.platform.u202322849.charging.interfaces.rest;

import com.electromove.charging.platform.u202322849.charging.application.commands.CreateChargingSessionCommandHandler;
import com.electromove.charging.platform.u202322849.charging.domain.model.aggregates.ChargingSession;
import com.electromove.charging.platform.u202322849.charging.interfaces.rest.resources.ChargingSessionResource;
import com.electromove.charging.platform.u202322849.charging.interfaces.rest.resources.CreateChargingSessionResource;
import com.electromove.charging.platform.u202322849.charging.interfaces.rest.transform.ChargingSessionAssembler;
import com.electromove.charging.platform.u202322849.shared.application.result.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import com.electromove.charging.platform.u202322849.charging.interfaces.rest.errors.ApiError;
import jakarta.validation.Valid;
import java.util.NoSuchElementException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class ChargingSessionsController {
    private final CreateChargingSessionCommandHandler handler;

    @Operation(summary = "Register a pending charging session and reserve station energy", responses = {
            @ApiResponse(responseCode = "201", description = "Session created"),
            @ApiResponse(responseCode = "400", description = "Invalid session data",
                    content = @Content(schema = @Schema(implementation = ApiError.class))),
            @ApiResponse(responseCode = "404", description = "Station not found",
                    content = @Content(schema = @Schema(implementation = ApiError.class))),
            @ApiResponse(responseCode = "409", description = "Station unavailable or concurrent reservation",
                    content = @Content(schema = @Schema(implementation = ApiError.class))),
            @ApiResponse(responseCode = "422", description = "Energy unit mismatch or insufficient energy",
                    content = @Content(schema = @Schema(implementation = ApiError.class)))
    })
    @PostMapping(value = "/api/v1/charging-sessions", consumes = "application/json", produces = "application/json")
    public ResponseEntity<ChargingSessionResource> create(@Valid @RequestBody CreateChargingSessionResource request) {
        var result = handler.handle(ChargingSessionAssembler.toCommand(request));
        return switch (result) {
            case Result.Success<ChargingSession, String> success ->
                    ResponseEntity.status(201).body(ChargingSessionAssembler.toResource(success.value()));
            case Result.Failure<ChargingSession, String> failure -> throw new NoSuchElementException(failure.error());
        };
    }
}
