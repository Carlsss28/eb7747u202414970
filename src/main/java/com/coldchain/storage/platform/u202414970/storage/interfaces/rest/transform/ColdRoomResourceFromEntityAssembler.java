package com.coldchain.storage.platform.u202414970.storage.interfaces.rest.transform;

import com.coldchain.storage.platform.u202414970.storage.domain.model.aggregates.ColdRoom;
import com.coldchain.storage.platform.u202414970.storage.interfaces.rest.resources.ColdRoomResource;

public class ColdRoomResourceFromEntityAssembler {
    public static ColdRoomResource toResourceFromEntity(ColdRoom entity) {
        return new ColdRoomResource(
                entity.getId(),
                entity.getRoomCode(),
                entity.getLocationCode(),
                StorageCapacityResourceFromValueObjectAssembler.toResourceFromValueObject(entity.getAvailableCapacity()),
                entity.getActiveBookingId(),
                entity.getRoomStatus().name());
    }
}
