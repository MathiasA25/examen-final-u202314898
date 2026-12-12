package com.blukflow.platform.u202314898.supply.domain.model.valueobjects;

import java.util.regex.Pattern;

public record ProductionLineCode(String value) {
    private static final Pattern PATTERN = Pattern.compile("^[A-Z]{3}-\\d{4}$");

    public ProductionLineCode{
        if (value == null || !PATTERN.matcher(value).matches()) {
            throw new IllegalArgumentException("order.line.code.invalid");
        }
    }

}
