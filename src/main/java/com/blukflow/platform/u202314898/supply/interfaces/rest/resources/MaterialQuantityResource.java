package com.blukflow.platform.u202314898.supply.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

/**
 * REST resource representing a material quantity with amount and unit.
 *
 * @param amount non-negative mass amount representable in DECIMAL(15,2)
 * @param unit   measurement unit (KG or TON)
 * @author Mathias Joaquin Acuache Lucas
 */

public record  MaterialQuantityResource(
        @NotNull(message =  "quantity.amount.required")
        @Schema(example = "3250.75")
        BigDecimal amount,

        @NotBlank(message = "quantity.unit.invalid")
        @Schema(example = "KG", allowableValues = {"KG", "TON"})
        String unit
) {
}
