package com.blukflow.platform.u202314898.supply.application.internal.commandservices;

import com.blukflow.platform.u202314898.shared.domain.result.Result;
import com.blukflow.platform.u202314898.supply.application.internal.eventhandlers.DispatchOrderCreatedEventHandler;
import com.blukflow.platform.u202314898.supply.domain.model.aggregates.DispatchOrder;
import com.blukflow.platform.u202314898.supply.domain.model.aggregates.MaterialSilo;
import com.blukflow.platform.u202314898.supply.domain.model.commands.CreateDispatchOrderCommand;
import com.blukflow.platform.u202314898.supply.domain.model.events.DispatchOrderCreatedEvent;
import com.blukflow.platform.u202314898.supply.domain.repositories.DispatchOrderRepository;
import com.blukflow.platform.u202314898.supply.domain.repositories.MaterialSiloRepository;
import com.blukflow.platform.u202314898.supply.domain.services.DispatchOrderCommandService;

import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;
import java.util.Optional;

/**
 * Implementation of the interface handling dispatch order creation.
 *
 * @author Mathias Joaquin Acuache Lucas
 */

@Service
@RequiredArgsConstructor
public class DispatchOrderCommandServiceImpl implements DispatchOrderCommandService {
    private final DispatchOrderRepository orderRepository;
    private final MaterialSiloRepository siloRepository;
    private final ApplicationEventPublisher eventPublisher;

    @Override
    @Transactional
    public Result<DispatchOrder> handle(CreateDispatchOrderCommand command) {
        DispatchOrder order;
        try {
            order = new DispatchOrder(command);
        } catch (IllegalArgumentException ex) {
            return Result.failure(ex.getMessage(), Result.ErrorType.BAD_REQUEST);
        }


        Optional<MaterialSilo> siloOpt = siloRepository.findById(order.getSiloId().value());
        if (siloOpt.isEmpty()) {
            return Result.failure("silo.not.found", Result.ErrorType.NOT_FOUND);
        }

        Result<Void> check = siloOpt.get().validateDispatchEligibility(order.getRequestedQuantity());
        if (check instanceof Result.Failure<Void> failure) {
            return Result.failure(failure.messageKey(), failure.errorType());
        }

        DispatchOrder saved = orderRepository.save(order);
        try {
            eventPublisher.publishEvent(new DispatchOrderCreatedEvent(
                    saved.getSiloId().value(),
                    saved.getId(),
                    saved.getRequestedQuantity(),
                    saved.getRequestedAt()
            ));

        } catch (DispatchOrderCreatedEventHandler.OrderEventFailureException ex) {
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return Result.failure(ex.getFailure().messageKey(), ex.getFailure().errorType());
        }
        return Result.success(saved);
    }

}