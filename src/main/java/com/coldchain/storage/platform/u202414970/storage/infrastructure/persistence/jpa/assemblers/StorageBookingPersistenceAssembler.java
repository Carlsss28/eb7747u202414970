package com.coldchain.storage.platform.u202414970.storage.infrastructure.persistence.jpa.assemblers;

import com.coldchain.storage.platform.u202414970.shared.domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.platform.u202414970.shared.infrastructure.persistence.jpa.embeddables.StorageCapacityPersistenceEmbeddable;
import com.coldchain.storage.platform.u202414970.storage.domain.model.aggregates.StorageBooking;
import com.coldchain.storage.platform.u202414970.storage.infrastructure.persistence.jpa.entities.StorageBookingEntity;


/**
 * Static assembler between storage booking domain and persistence representations.
 *
 * @author Carla Alejandra Gallardo Morales
 */
public final class StorageBookingPersistenceAssembler {

    private StorageBookingPersistenceAssembler() {
    }


    public static StorageBooking toDomainFromPersistence(StorageBookingEntity entity) {
        if (entity == null) return null;
        return StorageBooking.reconstitute(
                entity.getId(),
                entity.getRoomId(),
                entity.getCustomerCode(),
                toDomainFromPersistence(entity.getRequestedCapacity()),
                entity.getBookingStatus(),
                entity.getRequestedAt());
    }


    public static StorageBookingEntity toPersistenceFromDomain(StorageBooking storageBooking) {
        var entity = new StorageBookingEntity();
        if (storageBooking.getId() != null) {
            entity.setId(storageBooking.getId());
        }
        entity.setRoomId(storageBooking.getRoomId());
        entity.setCustomerCode(storageBooking.getCustomerCode());
        entity.setRequestedCapacity(toPersistenceFromDomain(storageBooking.getRequestedCapacity()));
        entity.setBookingStatus(storageBooking.getBookingStatus());
        entity.setRequestedAt(storageBooking.getRequestedAt());
        return entity;
    }

    private static StorageCapacity toDomainFromPersistence(StorageCapacityPersistenceEmbeddable value) {
        return value == null ? null : new StorageCapacity(value.getAmount(), value.getUnit());
    }

    private static StorageCapacityPersistenceEmbeddable toPersistenceFromDomain(StorageCapacity value) {
        return value == null ? null : new StorageCapacityPersistenceEmbeddable(value.amount(), value.unit());
    }
}
