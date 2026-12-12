package com.blukflow.platform.u202314898.shared.domain.valueobjects;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * @author Mathias Joaquin Acuache Lucas
 */
public record MaterialQuantity(BigDecimal amount, QuantityUnit unit) {

    private static final BigDecimal MAX_DECIMAL_15_2 = new BigDecimal("9999999999999.99");
    private static final int MAX_SCALE = 2;

    public MaterialQuantity {
        if (amount == null) {
            throw new IllegalArgumentException("storage.capacity.amount.required");
        }
        if (amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("storage.capacity.amount.negative");
        }
        BigDecimal stripped = amount.stripTrailingZeros();
        if (stripped.scale() > MAX_SCALE || amount.compareTo(MAX_DECIMAL_15_2) > 0) {
            throw new IllegalArgumentException("storage.capacity.amount.scale.invalid");
        }
        if (unit == null) {
            throw new IllegalArgumentException("storage.capacity.unit.invalid");
        }
    }

    public boolean isPositive() {
        return this.amount.compareTo(BigDecimal.ZERO) > 0;
    }


    public boolean hasSameUnit(MaterialQuantity other) {
        return other != null && this.unit == other.unit;
    }

    public boolean canCover(MaterialQuantity requested) {
        return hasSameUnit(requested) && this.amount.compareTo(requested.amount) >= 0;
    }

    public MaterialQuantity subtract(MaterialQuantity requested) {
        if (requested == null) {
            throw new IllegalArgumentException("storage.capacity.required");
        }
        if (this.unit != requested.unit) {
            throw new IllegalArgumentException("cold.room.unit.mismatch");
        }
        BigDecimal remaining = this.amount.subtract(requested.amount);
        if (remaining.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("cold.room.capacity.insufficient");
        }
        return new MaterialQuantity(remaining, this.unit);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof MaterialQuantity that)) return false;
        return this.unit == that.unit && this.amount.compareTo(that.amount) == 0;
    }

    @Override
    public int hashCode() {
        BigDecimal normalized = this.amount.compareTo(BigDecimal.ZERO) == 0
                ? BigDecimal.ZERO
                : this.amount.stripTrailingZeros();
        return Objects.hash(normalized, this.unit);
    }
}