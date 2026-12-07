package com.electromove.charging.platform.u202322849.charging.infrastructure.persistence.jpa.entities;

import com.electromove.charging.platform.u202322849.shared.domain.model.valueobjects.EnergyUnit;
import com.electromove.charging.platform.u202322849.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import com.electromove.charging.platform.u202322849.charging.domain.model.valueobjects.SessionStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity(name = "ChargingSession")
public class ChargingSessionEntity extends AuditableAbstractPersistenceEntity {
    @Column(nullable = false)
    private Long stationId;

    @Column(nullable = false, length = 6)
    private String vehiclePlate;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal requestedEnergyAmount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 3)
    private EnergyUnit requestedEnergyUnit;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SessionStatus sessionStatus;

    @Column(nullable = false)
    private LocalDateTime requestedAt;
}
