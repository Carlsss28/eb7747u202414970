package com.coldchain.storage.platform.u202414970.storage.infrastructure.persistence.jpa.assemblers;

import com.coldchain.storage.platform.u202414970.shared.domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.platform.u202414970.shared.infrastructure.persistence.jpa.embeddables.StorageCapacityPersistenceEmbeddable;
import com.coldchain.storage.platform.u202414970.storage.domain.model.aggregates.ColdRoom;
import com.coldchain.storage.platform.u202414970.storage.infrastructure.persistence.jpa.entities.ColdRoomEntity;

/**
 * Static assembler between cold room domain and persistence representations.
 *
 * @author Carla Alejandra Gallardo Morales
 */
public final class ColdRoomPersistenceAssembler {

    private ColdRoomPersistenceAssembler() {
    }

    public static ColdRoom toDomainFromPersistence(ColdRoomEntity entity) {
        if (entity == null) return null;
        return ColdRoom.reconstitute(
                entity.getId(),
                entity.getRoomCode(),
                entity.getLocationCode(),
                toDomainFromPersistence(entity.getAvailableCapacity()),
                entity.getActiveBookingId());

    }


    public static ColdRoomEntity toPersistenceFromDomain(ColdRoom coldRoom) {
        var entity = new ColdRoomEntity();
        if (coldRoom.getId() != null) {
            entity.setId(coldRoom.getId());
        }
        entity.setRoomCode(coldRoom.getRoomCode());
        entity.setLocationCode(coldRoom.getLocationCode());
        entity.setAvailableCapacity(toPersistenceFromDomain(coldRoom.getAvailableCapacity()));
        entity.setActiveBookingId(coldRoom.getActiveBookingId());

        return entity;
    }

    private static StorageCapacity toDomainFromPersistence(StorageCapacityPersistenceEmbeddable value) {
        return value == null ? null : new StorageCapacity(value.getAmount(), value.getUnit());
    }

    private static StorageCapacityPersistenceEmbeddable toPersistenceFromDomain(StorageCapacity value) {
        return value == null ? null : new StorageCapacityPersistenceEmbeddable(value.amount(), value.unit());
    }
}
