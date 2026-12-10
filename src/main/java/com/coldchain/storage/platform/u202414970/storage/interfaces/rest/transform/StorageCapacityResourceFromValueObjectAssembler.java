package com.coldchain.storage.platform.u202414970.storage.interfaces.rest.transform;

import com.coldchain.storage.platform.u202414970.shared.domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.platform.u202414970.storage.interfaces.rest.resources.StorageCapacityResource;

public class StorageCapacityResourceFromValueObjectAssembler {
    public static StorageCapacityResource toResourceFromValueObject(StorageCapacity valueObject) {
        return new StorageCapacityResource(valueObject.amount(), valueObject.unit().name());
    }
}
