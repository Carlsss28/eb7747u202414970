package com.coldchain.storage.platform.u202414970.shared.infrastructure.persistence.jpa.embeddables;

import com.coldchain.storage.platform.u202414970.shared.domain.model.valueobjects.CapacityUnit;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Embeddable
@Getter
@NoArgsConstructor(access = lombok.AccessLevel.PROTECTED)
public class StorageCapacityPersistenceEmbeddable {

    @Column(name = "amount", nullable = false, precision = 15, scale = 2)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(name = "unit", nullable = false, length = 3)
    private CapacityUnit unit;

    /**
     * Creates the embeddable with the given values.
     *
     * @param amount The capacity amount.
     * @param unit   The capacity unit.
     */
    public StorageCapacityPersistenceEmbeddable(BigDecimal amount, CapacityUnit unit) {
        this.amount = amount;
        this.unit = unit;
    }
}
