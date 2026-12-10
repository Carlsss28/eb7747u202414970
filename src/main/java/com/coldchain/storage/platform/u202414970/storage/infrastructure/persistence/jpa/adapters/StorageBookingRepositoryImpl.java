package com.coldchain.storage.platform.u202414970.storage.infrastructure.persistence.jpa.adapters;

import com.coldchain.storage.platform.u202414970.shared.infrastructure.events.DomainEventPublisher;
import com.coldchain.storage.platform.u202414970.storage.domain.model.aggregates.StorageBooking;
import com.coldchain.storage.platform.u202414970.storage.domain.repository.StorageBookingRepository;
import com.coldchain.storage.platform.u202414970.storage.infrastructure.persistence.jpa.assemblers.StorageBookingPersistenceAssembler;
import com.coldchain.storage.platform.u202414970.storage.infrastructure.persistence.jpa.repositories.StorageBookingPersistenceRepository;
import org.springframework.stereotype.Repository;

@Repository
public class StorageBookingRepositoryImpl implements StorageBookingRepository {

    private final StorageBookingPersistenceRepository storageBookingPersistenceRepository;
    private final DomainEventPublisher domainEventPublisher;

    public StorageBookingRepositoryImpl(
            StorageBookingPersistenceRepository storageBookingPersistenceRepository,
            DomainEventPublisher domainEventPublisher) {
        this.storageBookingPersistenceRepository = storageBookingPersistenceRepository;
        this.domainEventPublisher = domainEventPublisher;
    }

    @Override
    public StorageBooking save(StorageBooking storageBooking) {
        boolean isNew = storageBooking.getId() == null;
        var savedEntity = storageBookingPersistenceRepository.saveAndFlush(StorageBookingPersistenceAssembler.toPersistenceFromDomain(storageBooking));
        var savedStorageBooking = StorageBookingPersistenceAssembler.toDomainFromPersistence(savedEntity);
        if (isNew) {
            savedStorageBooking.onCreated();
            domainEventPublisher.publishAndClearEvents(savedStorageBooking);
        }
        return savedStorageBooking;
    }
}
