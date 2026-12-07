package com.electromove.charging.platform.u202322849.charging.infrastructure.persistence.jpa.entities;

import com.electromove.charging.platform.u202322849.shared.domain.model.valueobjects.EnergyUnit;
import com.electromove.charging.platform.u202322849.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Version;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Entity(name = "ChargingStation")
public class ChargingStationEntity extends AuditableAbstractPersistenceEntity {
    @Column(nullable = false, unique = true, length = 9)
    private String stationCode;

    @Column(nullable = false)
    private String locationCode;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal availableEnergyAmount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 3)
    private EnergyUnit availableEnergyUnit;

    private Long activeSessionId;

    @Version
    private Long version;
}
