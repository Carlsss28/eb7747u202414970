package com.coldchain.storage.platform.u202414970.storage.domain.model.aggregates;

import com.coldchain.storage.platform.u202414970.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.coldchain.storage.platform.u202414970.storage.domain.model.valueobjects.RoomStatus;
import com.coldchain.storage.platform.u202414970.shared.domain.model.valueobjects.StorageCapacity;
import lombok.Getter;

import java.util.Objects;


@Getter
public class ColdRoom extends AbstractDomainAggregateRoot<ColdRoom> {



    private Long id;
    private String roomCode;
    private String locationCode;
    private StorageCapacity availableCapacity;
    private Long activeBookingId;

    public ColdRoom(String roomCode, String locationCode, StorageCapacity availableCapacity) {
        if (roomCode == null ) {
            throw new IllegalArgumentException("Room code must follow the format");
        }
        if (locationCode == null || locationCode.isBlank()) {
            throw new IllegalArgumentException("Location code must not be null or blank");
        }
        this.roomCode = roomCode;
        this.locationCode = locationCode;
        this.availableCapacity = Objects.requireNonNull(availableCapacity, "availableCapacity must not be null");
        this.activeBookingId = null;
    }

    public static ColdRoom reconstitute(Long id, String roomCode, String locationCode,
                                        StorageCapacity availableCapacity, Long activeBookingId) {
        var coldRoom = new ColdRoom(roomCode, locationCode, availableCapacity);
        coldRoom.id = id;
        coldRoom.activeBookingId = activeBookingId;
        return coldRoom;
    }

    public RoomStatus getRoomStatus() {
        return availableCapacity.isPositive() && activeBookingId == null
                ? RoomStatus.AVAILABLE
                : RoomStatus.UNAVAILABLE;
    }

    public boolean isEligibleForBooking() {
        return getRoomStatus() == RoomStatus.AVAILABLE;
    }

    public boolean hasSameUnitAs(StorageCapacity requestedCapacity) {
        return availableCapacity.hasSameUnitAs(requestedCapacity);
    }

    public boolean hasEnoughCapacityFor(StorageCapacity requestedCapacity) {
        return hasSameUnitAs(requestedCapacity) && !requestedCapacity.isGreaterThan(availableCapacity);
    }

    public boolean hasProcessedBooking(Long bookingId) {
        return bookingId != null && bookingId.equals(activeBookingId);
    }

    public void subtractAvailableCapacity(StorageCapacity requestedCapacity) {
        if (!hasEnoughCapacityFor(requestedCapacity)) {
            throw new IllegalStateException("Insufficient available storage capacity");
        }
        this.availableCapacity = this.availableCapacity.subtract(requestedCapacity);
    }

    public void assignActiveBooking(Long bookingId) {
        Objects.requireNonNull(bookingId, "bookingId must not be null");
        if (activeBookingId != null) {
            throw new IllegalStateException("Cold room is unavailable");
        }
        this.activeBookingId = bookingId;
    }
}
