package com.blukflow.platform.u202314898.supply.interfaces.rest.transform;

import com.blukflow.platform.u202314898.shared.domain.valueobjects.MaterialQuantity;
import com.blukflow.platform.u202314898.shared.domain.valueobjects.QuantityUnit;
import com.blukflow.platform.u202314898.supply.domain.model.commands.CreateDispatchOrderCommand;
import com.blukflow.platform.u202314898.supply.interfaces.rest.resources.CreateDispatchOrderResource;
import com.blukflow.platform.u202314898.supply.interfaces.rest.resources.MaterialQuantityResource;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.regex.Pattern;


/**
 *
 * @author Mathias Joaquin Acuache Lucas
 */

public final class CreateDispatchOrderCommandFromResourceAssembler {
    private static final Pattern STRICT_REGEX = Pattern.compile("^\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}$");
    private static final DateTimeFormatter STRICT_FMT =
            DateTimeFormatter.ofPattern("uuuu-MM-dd HH:mm:ss").withResolverStyle(ResolverStyle.STRICT);

    private CreateDispatchOrderCommandFromResourceAssembler() {}

    public static CreateDispatchOrderCommand toCommandFromResource(CreateDispatchOrderResource r) {
        return new CreateDispatchOrderCommand(
                r.siloId(), r.productionLineCode(),
                parseQty(r.requestedQuantity()), parseDateTime(r.requestedAt())
        );
    }

    private static MaterialQuantity parseQty(MaterialQuantityResource q) {
        if (q == null) throw new IllegalArgumentException("quantity.required");
        if (q.unit() == null || q.unit().isBlank()) throw new IllegalArgumentException("quantity.unit.invalid");
        try {
            return new MaterialQuantity(q.amount(), QuantityUnit.valueOf(q.unit()));
        } catch (IllegalArgumentException ex) {
            String key = ex.getMessage() != null && ex.getMessage().startsWith("quantity.")
                    ? ex.getMessage() : "quantity.unit.invalid";
            throw new IllegalArgumentException(key);
        }
    }

    private static LocalDateTime parseDateTime(String raw) {
        if (raw == null || raw.isBlank()) throw new IllegalArgumentException("order.requested.at.required");
        if (!STRICT_REGEX.matcher(raw).matches()) throw new IllegalArgumentException("order.requested.at.invalid.format");
        try {
            return LocalDateTime.parse(raw, STRICT_FMT);
        } catch (DateTimeParseException ex) {
            throw new IllegalArgumentException("order.requested.at.invalid.format");
        }
    }
}
