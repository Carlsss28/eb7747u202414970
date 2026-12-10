package com.coldchain.storage.platform.u202414970.storage.infrastructure.persistence.jpa.entities;

import com.coldchain.storage.platform.u202414970.shared.infrastructure.persistence.jpa.embeddables.StorageCapacityPersistenceEmbeddable;
import com.coldchain.storage.platform.u202414970.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import com.coldchain.storage.platform.u202414970.storage.domain.model.valueobjects.BookingStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * JPA persistence entity for storage bookings.
 *
 * @author Carla Alejandra Gallardo Morales
 */
@Entity
@Table(name = "storage_bookings")
@Getter
@Setter
@NoArgsConstructor
public class StorageBookingEntity extends AuditableAbstractPersistenceEntity {

    @Column(name = "room_id", nullable = false)
    private Long roomId;

    @Column(name = "customer_code", nullable = false)
    private String customerCode;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "amount", column = @Column(name = "requested_capacity_amount", nullable = false, precision = 15, scale = 2)),
            @AttributeOverride(name = "unit", column = @Column(name = "requested_capacity_unit", nullable = false, length = 3))})
    private StorageCapacityPersistenceEmbeddable requestedCapacity;

    @Enumerated(EnumType.STRING)
    @Column(name = "booking_status", nullable = false)
    private BookingStatus bookingStatus;

    @Column(name = "requested_at", nullable = false)
    private LocalDateTime requestedAt;
}
