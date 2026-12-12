package com.blukflow.platform.u202314898.supply.domain.model.aggregates;

import com.blukflow.platform.u202314898.shared.domain.model.aggregates.AuditableAbstractAggregateRoot;
import com.blukflow.platform.u202314898.shared.domain.valueobjects.MaterialQuantity;
import com.blukflow.platform.u202314898.supply.domain.model.commands.CreateDispatchOrderCommand;
import com.blukflow.platform.u202314898.supply.domain.model.valueobjects.DispatchStatus;
import com.blukflow.platform.u202314898.supply.domain.model.valueobjects.ProductionLineCode;
import com.blukflow.platform.u202314898.supply.domain.model.valueobjects.SiloId;

import lombok.Getter;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;



/**
 * Aggregate Root for a production line dispatch order in PENDING status.
 * Enforces positive quantity and America/Lima non-future timestamp invariants.
 * @author Mathias Joaquin Acuache Lucas
 */

@Getter

public class DispatchOrder extends AuditableAbstractAggregateRoot {

    private static final ZoneId LIMA_ZONE = ZoneId.of("America/Lima");

    private final Long id;
    private final SiloId siloId;
    private final ProductionLineCode productionLineCode;
    private final MaterialQuantity requestedQuantity;
    private final DispatchStatus dispatchStatus;
    private final LocalDateTime requestedAt;



    public DispatchOrder(CreateDispatchOrderCommand cmd) {

        if (cmd == null) throw new IllegalArgumentException("error.validation.failed");
        if (cmd.requestedQuantity() == null) throw new IllegalArgumentException("quantity.required");
        if (!cmd.requestedQuantity().isPositive()) throw new IllegalArgumentException("quantity.amount.not.positive");
        if (cmd.requestedAt() == null) throw new IllegalArgumentException("order.requested.at.required");
        if (cmd.requestedAt().isAfter(LocalDateTime.now(LIMA_ZONE)))
            throw new IllegalArgumentException("order.requested.at.future");

        this.id = null;
        this.siloId = new SiloId(cmd.siloId());
        this.productionLineCode = new ProductionLineCode(cmd.productionLineCode());
        this.requestedQuantity = cmd.requestedQuantity();
        this.dispatchStatus = DispatchStatus.PENDING;
        this.requestedAt = cmd.requestedAt();

    }


    private DispatchOrder(Long id, SiloId siloId, ProductionLineCode productionLineCode,
                          MaterialQuantity requestedQuantity, DispatchStatus dispatchStatus,
                          LocalDateTime requestedAt, Instant createdAt, Instant updatedAt) {
        this.id = id;
        this.siloId = siloId;
        this.productionLineCode = productionLineCode;
        this.requestedQuantity = requestedQuantity;
        this.dispatchStatus = dispatchStatus;
        this.requestedAt = requestedAt;
        applyAuditMetadata(createdAt, updatedAt);

    }


    public static DispatchOrder rehydrate(Long id, SiloId siloId, ProductionLineCode productionLineCode,
                                          MaterialQuantity requestedQuantity, DispatchStatus dispatchStatus,
                                          LocalDateTime requestedAt, Instant createdAt, Instant updatedAt) {
        return new DispatchOrder(id, siloId, productionLineCode, requestedQuantity, dispatchStatus, requestedAt, createdAt, updatedAt);

    }

}
