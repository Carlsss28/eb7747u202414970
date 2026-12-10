package com.coldchain.storage.platform.u202414970.storage.domain.model.aggregates;

import com.coldchain.storage.platform.u202414970.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.coldchain.storage.platform.u202414970.storage.domain.model.event.StorageBookingCreatedEvent;
import com.coldchain.storage.platform.u202414970.storage.domain.model.valueobjects.BookingStatus;
import com.coldchain.storage.platform.u202414970.shared.domain.model.valueobjects.StorageCapacity;
import lombok.Getter;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Objects;

@Getter
public class StorageBooking extends AbstractDomainAggregateRoot<StorageBooking> {
    private static final ZoneId LIMA_ZONE = ZoneId.of("America/Lima");
    private Long id;
    private Long roomId;
    private String customerCode;
    private StorageCapacity requestedCapacity;
    private BookingStatus bookingStatus;
    private LocalDateTime requestedAt;

    public StorageBooking(Long roomId, String customerCode, StorageCapacity requestedCapacity, LocalDateTime requestedAt) {
        if (roomId == null || roomId <= 0) {
            throw new IllegalArgumentException("Room id must be a positive number");
        }
        if (customerCode == null ) {
            throw new IllegalArgumentException("Customer code must have 3 uppercase letters followed by 3 digits");
        }
        Objects.requireNonNull(requestedCapacity, "requestedCapacity must not be null");
        if (!requestedCapacity.isPositive()) {
            throw new IllegalArgumentException("Requested capacity must be greater than zero");
        }
        Objects.requireNonNull(requestedAt, "requestedAt must not be null");
        if (requestedAt.isAfter(LocalDateTime.now(LIMA_ZONE))) {
            throw new IllegalArgumentException("Requested at must not be in the future");
        }
        this.roomId = roomId;
        this.customerCode = customerCode;
        this.requestedCapacity = requestedCapacity;
        this.requestedAt = requestedAt;
        this.bookingStatus = BookingStatus.PENDING;
    }
    public static StorageBooking reconstitute(Long id, Long roomId, String customerCode,
                                              StorageCapacity requestedCapacity, BookingStatus bookingStatus,
                                              LocalDateTime requestedAt) {
        var booking = new StorageBooking(roomId, customerCode, requestedCapacity, requestedAt);
        booking.id = id;
        booking.bookingStatus = Objects.requireNonNull(bookingStatus, "bookingStatus must not be null");
        return booking;
    }

    public void onCreated() {
        if (id == null) {
            throw new IllegalStateException("Booking id must be assigned before publishing the created event");
        }
        registerDomainEvent(StorageBookingCreatedEvent.from(this));
    }
}
