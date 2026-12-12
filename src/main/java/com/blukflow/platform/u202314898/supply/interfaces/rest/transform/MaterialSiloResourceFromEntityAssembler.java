package com.blukflow.platform.u202314898.supply.interfaces.rest.transform;

import com.blukflow.platform.u202314898.supply.domain.model.aggregates.MaterialSilo;
import com.blukflow.platform.u202314898.supply.interfaces.rest.resources.MaterialQuantityResource;
import com.blukflow.platform.u202314898.supply.interfaces.rest.resources.MaterialSiloResource;

/**
 * Assembler class for transforming entities into  representations.
 *
 * @author Mathias Joaquin Acuache Lucas
 */
public class MaterialSiloResourceFromEntityAssembler {

    private MaterialSiloResourceFromEntityAssembler() {}

    public static MaterialSiloResource toResourceFromEntity(MaterialSilo e){
        var qty = new MaterialQuantityResource(e.getAvailableQuantity().amount(), e.getAvailableQuantity().unit().name());
        return new MaterialSiloResource(e.getId(), e.getSiloCode().value(), e.getLocationCode().value(), qty, e.getActiveOrderId(), e.getSiloStatus());
    }

}
