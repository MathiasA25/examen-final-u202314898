package com.blukflow.platform.u202314898.supply.interfaces.rest.resources;

import com.blukflow.platform.u202314898.supply.domain.model.valueobjects.SiloStatus;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.ALWAYS)
public record MaterialSiloResource(
        Long id,
        String siloCode,
        String locationCode,
        MaterialQuantityResource availableQuantity,
        Long activeOrderId,
        SiloStatus siloStatus
) {
}
