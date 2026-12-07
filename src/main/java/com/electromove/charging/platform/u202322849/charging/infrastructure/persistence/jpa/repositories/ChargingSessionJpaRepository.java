package com.electromove.charging.platform.u202322849.charging.infrastructure.persistence.jpa.repositories;

import com.electromove.charging.platform.u202322849.charging.infrastructure.persistence.jpa.entities.ChargingSessionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChargingSessionJpaRepository extends JpaRepository<ChargingSessionEntity, Long> {}
