package com.coldchain.storage.platform.u202414970.storage.infrastructure.persistence.jpa.entities;

import com.coldchain.storage.platform.u202414970.shared.infrastructure.persistence.jpa.embeddables.StorageCapacityPersistenceEmbeddable;
import com.coldchain.storage.platform.u202414970.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

    @Entity
    @Table(name = "cold_rooms")
    @Getter
    @Setter
    @NoArgsConstructor

    public class ColdRoomEntity extends AuditableAbstractPersistenceEntity {

        @Column(name = "room_code", nullable = false, unique = true)
        private String roomCode;

        @Column(name = "location_code", nullable = false)
        private String locationCode;

        @Embedded
        @AttributeOverrides({
                @AttributeOverride(name = "amount", column = @Column(name = "available_capacity_amount", nullable = false, precision = 15, scale = 2)),
                @AttributeOverride(name = "unit", column = @Column(name = "available_capacity_unit", nullable = false, length = 3))})
        private StorageCapacityPersistenceEmbeddable availableCapacity;

        @Column(name = "active_booking_id")
        private Long activeBookingId;

        @Version
        @Column(nullable = false)
        private Long version;
    }
