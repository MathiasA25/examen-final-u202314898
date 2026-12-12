package com.blukflow.platform.u202314898.supply.domain.model.valueobjects;

import java.util.regex.Pattern;

/**
 *
 * @autho Mathias Joaquin Acuache Lucas u202314898
 */

public record SiloCode(String value) {

    private static final Pattern PATTERN = Pattern.compile("^BF-\\d{6}$");

    public SiloCode{
        if (value == null || !PATTERN.matcher(value).matches()) {
            throw new IllegalArgumentException("silo.code.invalid");
        }
    }

}
