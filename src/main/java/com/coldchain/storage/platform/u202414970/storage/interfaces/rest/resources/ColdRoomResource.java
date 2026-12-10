package com.coldchain.storage.platform.u202414970.storage.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(
        name = "ColdRoomResponse",
        description = "Cold room information response",
        example = "{\"id\": 1, \"roomCode\": \"CC-420001\", \"locationCode\": \"LIM01\", \"availableCapacity\": {\"amount\": 9749.50, \"unit\": \"KG\"}, \"activeBookingId\": 1, \"roomStatus\": \"UNAVAILABLE\"}"
)
public record ColdRoomResource(
        @Schema(description = "Cold room unique identifier", example = "1")
        Long id,

        @Schema(description = "Room code", example = "CC-420001")
        String roomCode,

        @Schema(description = "Location code", example = "LIM01")
        String locationCode,

        StorageCapacityResource availableCapacity,

        @Schema(description = "Active booking identifier (null when there is none)", example = "1", nullable = true)
        Long activeBookingId,

        @Schema(description = "Calculated room status", example = "UNAVAILABLE", allowableValues = {"AVAILABLE", "UNAVAILABLE"})
        String roomStatus
) {
}

