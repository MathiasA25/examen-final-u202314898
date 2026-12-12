package com.blukflow.platform.u202314898.supply.domain.services;

import com.blukflow.platform.u202314898.shared.domain.result.Result;
import com.blukflow.platform.u202314898.supply.domain.model.aggregates.DispatchOrder;
import com.blukflow.platform.u202314898.supply.domain.model.commands.CreateDispatchOrderCommand;

/**
 * Service interface for handling dispatch order commands.
 *
 * @author Mathias Joaquin Acuache Lucas
 */

public interface DispatchOrderCommandService {

    Result<DispatchOrder> handle(CreateDispatchOrderCommand command);

}
