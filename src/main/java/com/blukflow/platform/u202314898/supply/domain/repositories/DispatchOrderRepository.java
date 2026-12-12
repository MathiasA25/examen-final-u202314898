package com.blukflow.platform.u202314898.supply.domain.repositories;

import com.blukflow.platform.u202314898.supply.domain.model.aggregates.DispatchOrder;

/**
 * @author Mathias Joaquin Acuache Lucas
 */

public interface DispatchOrderRepository {
    DispatchOrder save(DispatchOrder order);
}
