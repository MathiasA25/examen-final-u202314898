package com.blukflow.platform.u202314898.supply.interfaces.rest.transform;

import com.blukflow.platform.u202314898.supply.domain.model.aggregates.DispatchOrder;
import com.blukflow.platform.u202314898.supply.interfaces.rest.resources.DispatchOrderResource;
import com.blukflow.platform.u202314898.supply.interfaces.rest.resources.MaterialQuantityResource;

public final class DispatchOrderResourceFromEntityAssembler {
    private DispatchOrderResourceFromEntityAssembler() {}

    public static DispatchOrderResource toResourceFromEntity(DispatchOrder e) {
        var qty = new MaterialQuantityResource(e.getRequestedQuantity().amount(), e.getRequestedQuantity().unit().name());
        return new DispatchOrderResource(
                e.getId(), e.getSiloId().value(), e.getProductionLineCode().value(),
                qty, e.getRequestedAt(), e.getDispatchStatus()
        );
    }
}
