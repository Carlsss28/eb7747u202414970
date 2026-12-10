package com.coldchain.storage.platform.u202414970.storage.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

@Schema(name = "StorageCapacityResponse", description = "Storage capacity information")
public record StorageCapacityResource(
        @Schema(description = "Capacity amount", example = "2250.50")
        BigDecimal amount,

        @Schema(description = "Capacity unit", example = "KG", allowableValues = {"KG", "TON"})
        String unit
) {
}

