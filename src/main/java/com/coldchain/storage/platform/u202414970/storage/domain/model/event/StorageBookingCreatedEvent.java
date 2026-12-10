package com.coldchain.storage.platform.u202414970.storage.domain.model.event;

import com.coldchain.storage.platform.u202414970.shared.domain.model.valueobjects.StorageCapacity;
import com.coldchain.storage.platform.u202414970.storage.domain.model.aggregates.StorageBooking;

import java.time.LocalDateTime;

public record StorageBookingCreatedEvent(
        Long roomId,
        Long bookingId,
        StorageCapacity requestedCapacity,
        LocalDateTime requestedAt) {

    public static StorageBookingCreatedEvent from(StorageBooking booking) {
        return new StorageBookingCreatedEvent(
                booking.getRoomId(),
                booking.getId(),
                booking.getRequestedCapacity(),
                booking.getRequestedAt());
    }
}