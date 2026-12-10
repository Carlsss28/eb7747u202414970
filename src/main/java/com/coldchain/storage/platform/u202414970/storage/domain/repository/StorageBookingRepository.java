package com.coldchain.storage.platform.u202414970.storage.domain.repository;

import com.coldchain.storage.platform.u202414970.storage.domain.model.aggregates.StorageBooking;

import java.util.List;
import java.util.Optional;

public interface StorageBookingRepository {
    Optional<StorageBooking> findById(Long id);

    List<StorageBooking> findAll();

    StorageBooking save(StorageBooking booking);

    boolean existsByCustomerId(String customerId);
}
