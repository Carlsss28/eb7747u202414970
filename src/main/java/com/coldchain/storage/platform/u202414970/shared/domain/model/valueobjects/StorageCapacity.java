package com.coldchain.storage.platform.u202414970.shared.domain.model.valueobjects;

import java.math.BigDecimal;
import java.util.Objects;

public record StorageCapacity(BigDecimal amount, CapacityUnit unit) {
    private static final int MAX_SCALE = 2;
    private static final int MAX_INTEGER_DIGITS = 13;

    public StorageCapacity {
        if (amount == null) {
            throw new IllegalArgumentException("Storage capacity amount must not be null");
        }
        if (unit == null) {
            throw new IllegalArgumentException("Storage capacity unit must not be null");
        }
        if (amount.signum() < 0) {
            throw new IllegalArgumentException("Storage capacity amount must not be negative");
        }
        var normalizedAmount = amount.stripTrailingZeros();
        if (normalizedAmount.scale() > MAX_SCALE) {
            throw new IllegalArgumentException("Storage capacity amount must have at most two decimals");
        }
        if (normalizedAmount.precision() - normalizedAmount.scale() > MAX_INTEGER_DIGITS) {
            throw new IllegalArgumentException("Storage capacity amount exceeds the allowed precision");
        }
    }

    public StorageCapacity(BigDecimal amount, String unit) {
        this(amount, unit == null ? null : CapacityUnit.valueOf(unit));
    }

    public boolean isPositive() {
        return amount.signum() > 0;
    }

    public boolean hasSameUnitAs(StorageCapacity other) {
        return other != null && this.unit == other.unit;
    }

    public boolean isGreaterThan(StorageCapacity other) {
        requireSameUnit(other);
        return this.amount.compareTo(other.amount) > 0;
    }
    public StorageCapacity subtract(StorageCapacity other) {
        requireSameUnit(other);
        var result = this.amount.subtract(other.amount);
        if (result.signum() < 0) {
            throw new IllegalArgumentException("Storage capacity subtraction must not produce a negative amount");
        }
        return new StorageCapacity(result, this.unit);
    }
    private void requireSameUnit(StorageCapacity other) {
        if (!hasSameUnitAs(other)) {
            throw new IllegalArgumentException("Storage capacity units must match");
        }
    }
    /**
     * Compares two capacities by numeric amount (ignoring scale) and unit.
     *
     * @param o The object to compare.
     * @return true if both capacities are equivalent.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof StorageCapacity other)) return false;
        return this.unit == other.unit && this.amount.compareTo(other.amount) == 0;
    }

    /**
     * Hash code consistent with {@link #equals(Object)}.
     *
     * @return The hash code.
     */
    @Override
    public int hashCode() {
        return Objects.hash(amount.stripTrailingZeros(), unit);
    }

}
