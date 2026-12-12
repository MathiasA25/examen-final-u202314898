package com.blukflow.platform.u202314898.supply.domain.model.commands;

import com.blukflow.platform.u202314898.shared.domain.valueobjects.MaterialQuantity;

import java.time.LocalDateTime;

public record CreateDispatchOrderCommand(

        Long siloId,
        String productionLineCode,
        MaterialQuantity requestedQuantity,
        LocalDateTime requestedAt

) {
}
