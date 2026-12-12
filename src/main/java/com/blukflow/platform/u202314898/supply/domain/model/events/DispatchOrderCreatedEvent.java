package com.blukflow.platform.u202314898.supply.domain.model.events;

import com.blukflow.platform.u202314898.shared.domain.valueobjects.MaterialQuantity;

import java.time.LocalDateTime;

public record DispatchOrderCreatedEvent(
        Long siloId,
        Long orderId,
        MaterialQuantity requestedQuantity,
        LocalDateTime requestedAT
) {
}
