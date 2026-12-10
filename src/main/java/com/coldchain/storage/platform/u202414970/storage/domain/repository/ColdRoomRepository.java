package com.coldchain.storage.platform.u202414970.storage.domain.repository;

import com.coldchain.storage.platform.u202414970.storage.domain.model.aggregates.ColdRoom;

import java.util.List;
import java.util.Optional;

public interface ColdRoomRepository {
    Optional<ColdRoom> findById(Long id);

    List<ColdRoom> findAll();

    ColdRoom save(ColdRoom profile);

    boolean existsByRoomCode(String roomCode);
}
