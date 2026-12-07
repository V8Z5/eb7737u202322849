package com.electromove.charging.platform.u202322849.shared.domain.model.valueobjects;

import java.math.BigDecimal;

public record Energy(BigDecimal amount, EnergyUnit unit) {
    private static final BigDecimal MAX_AMOUNT = new BigDecimal("9999999999999.99");

    public Energy {
        if (amount == null || unit == null || amount.signum() < 0 || amount.scale() > 2
                || amount.compareTo(MAX_AMOUNT) > 0) {
            throw new IllegalArgumentException("energy.invalid");
        }

        amount = amount.signum() == 0 ? BigDecimal.ZERO.setScale(2) : amount.setScale(2);
    }

    public Energy subtract(Energy requested) {
        if (requested == null || requested.unit != unit) {
            throw new IllegalArgumentException("energy.unitMismatch");
        }
        if (requested.amount.compareTo(amount) > 0) {
            throw new IllegalArgumentException("energy.insufficient");
        }
        return new Energy(amount.subtract(requested.amount), unit);
    }
}
