package com.blukflow.platform.u202314898.supply.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * Request payload for creating a dispatch order, validated against the API contract.
 *
 * @author Mathias Joaquin Acuache Lucas
 */

public record CreateDispatchOrderResource(
        @NotNull(message = "order.silo.id.invalid")
        @Schema(example = "1")
        Long siloId,

        @NotBlank(message = "order.line.code.invalid")
        @Schema(example = "LIN583")
        String productionLineCode,

        @Valid
        @NotNull(message = "quantity.required")
        MaterialQuantityResource requestedQuantity,

        @NotBlank(message = "order.requested.at.required")
        @Schema(example = "2026-12-01 07:00:00", description = "Strict yyyy-MM-dd HH:mm:ss (America/Lima)")
        String requestedAt

) {}

