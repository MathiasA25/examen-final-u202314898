package com.blukflow.platform.u202314898.supply.interfaces.rest.resources;

import com.blukflow.platform.u202314898.supply.domain.model.valueobjects.DispatchStatus;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDateTime;

public record DispatchOrderResource(
        Long id,
        Long siloId,
        String productionLineCode,
        MaterialQuantityResource requestedQuantity,
        @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
        LocalDateTime requestedAt,
        DispatchStatus dispatchStatus

) {}