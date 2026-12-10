package com.coldchain.storage.platform.u202414970.storage.infrastructure.persistence.jpa.repositories;

import com.coldchain.storage.platform.u202414970.storage.infrastructure.persistence.jpa.entities.ColdRoomEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ColdRoomPersistenceRepository extends JpaRepository<ColdRoomEntity, Long> {
}
