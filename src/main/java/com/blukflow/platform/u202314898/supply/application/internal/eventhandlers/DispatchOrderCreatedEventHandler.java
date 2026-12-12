package com.blukflow.platform.u202314898.supply.application.internal.eventhandlers;

import com.blukflow.platform.u202314898.shared.domain.result.Result;
import com.blukflow.platform.u202314898.supply.domain.model.aggregates.MaterialSilo;
import com.blukflow.platform.u202314898.supply.domain.model.events.DispatchOrderCreatedEvent;
import com.blukflow.platform.u202314898.supply.domain.repositories.MaterialSiloRepository;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

/**
 * Event handler for that updates the corresponding
 * with the new order information.
 *
 * @author Mathias Joaquin Acuache Lucas
 */

@Component

@RequiredArgsConstructor

public class DispatchOrderCreatedEventHandler {

    private static final Logger LOGGER = LoggerFactory.getLogger(DispatchOrderCreatedEventHandler.class);
    private final MaterialSiloRepository siloRepository;

    @EventListener
    public void on(DispatchOrderCreatedEvent event) {
        if (event == null || event.orderId() == null) return;

        MaterialSilo silo = siloRepository.findById(event.siloId())
                .orElseThrow(() -> new OrderEventFailureException(
                        new Result.Failure<>("silo.not.found", Result.ErrorType.NOT_FOUND)));

        if (silo.hasProcessedOrder(event.orderId())) {
            LOGGER.info("Event for orderId={} already processed on siloId={}.", event.orderId(), event.siloId());
            return;
        }


        Result<Void> assigned = silo.assignOrder(event.orderId(), event.requestedQuantity());
        if (assigned instanceof Result.Failure<Void> failure) {
            throw new OrderEventFailureException(failure);
        }

        siloRepository.save(silo);
        LOGGER.info("Silo id={} updated with activeOrderId={} and remaining={} {}.",
                silo.getId(), silo.getActiveOrderId(),
                silo.getAvailableQuantity().amount(), silo.getAvailableQuantity().unit());
    }

    @Getter
    public static class OrderEventFailureException extends RuntimeException {
        private final Result.Failure<?> failure;
        public OrderEventFailureException(Result.Failure<?> failure) {
            super(failure.messageKey());
            this.failure = failure;
        }
    }
}