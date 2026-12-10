package com.coldchain.storage.platform.u202414970.storage.infrastructure.persistence.jpa.adapters;

import com.coldchain.storage.platform.u202414970.shared.infrastructure.events.DomainEventPublisher;
import com.coldchain.storage.platform.u202414970.storage.domain.model.aggregates.ColdRoom;
import com.coldchain.storage.platform.u202414970.storage.domain.repository.ColdRoomRepository;
import com.coldchain.storage.platform.u202414970.storage.infrastructure.persistence.jpa.assemblers.ColdRoomPersistenceAssembler;
import com.coldchain.storage.platform.u202414970.storage.infrastructure.persistence.jpa.repositories.ColdRoomPersistenceRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ColdRoomRepositoryImpl implements ColdRoomRepository {

    private final ColdRoomPersistenceRepository coldRoomPersistenceRepository;
    private final DomainEventPublisher domainEventPublisher;

    public ColdRoomRepositoryImpl(
            ColdRoomPersistenceRepository coldRoomPersistenceRepository,
            DomainEventPublisher domainEventPublisher) {
        this.coldRoomPersistenceRepository = coldRoomPersistenceRepository;
        this.domainEventPublisher = domainEventPublisher;
    }

    @Override
    public Optional<ColdRoom> findById(Long id) {
        return coldRoomPersistenceRepository.findById(id).map(ColdRoomPersistenceAssembler::toDomainFromPersistence);
    }

    @Override
    public List<ColdRoom> findAll() {
        return coldRoomPersistenceRepository.findAll().stream()
                .map(ColdRoomPersistenceAssembler::toDomainFromPersistence)
                .toList();
    }

    @Override
    public ColdRoom save(ColdRoom coldRoom) {
        var savedEntity = coldRoomPersistenceRepository.saveAndFlush(ColdRoomPersistenceAssembler.toPersistenceFromDomain(coldRoom));
        var savedColdRoom = ColdRoomPersistenceAssembler.toDomainFromPersistence(savedEntity);
        domainEventPublisher.publishAndClearEvents(coldRoom);
        return savedColdRoom;
    }

    @Override
    public long count() {
        return coldRoomPersistenceRepository.count();
    }
}

