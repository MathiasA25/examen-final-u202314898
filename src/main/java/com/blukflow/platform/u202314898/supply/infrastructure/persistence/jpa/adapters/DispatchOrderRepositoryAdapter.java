package com.blukflow.platform.u202314898.supply.infrastructure.persistence.jpa.adapters;

import com.blukflow.platform.u202314898.shared.domain.valueobjects.MaterialQuantity;
import com.blukflow.platform.u202314898.supply.domain.model.aggregates.DispatchOrder;
import com.blukflow.platform.u202314898.supply.domain.model.valueobjects.ProductionLineCode;
import com.blukflow.platform.u202314898.supply.domain.model.valueobjects.SiloId;
import com.blukflow.platform.u202314898.supply.domain.repositories.DispatchOrderRepository;
import com.blukflow.platform.u202314898.supply.infrastructure.persistence.jpa.entities.DispatchOrderEntity;
import com.blukflow.platform.u202314898.supply.infrastructure.persistence.jpa.repositories.DispatchOrderJpaRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/**
 * JPA adapter for the DispatchOrderRepository interface.
 * Responsible for converting between domain models and JPA entities,
 * and delegating persistence operations to the underlying JPA repository.
 *
 * @author Mathias Joaquin Acuache Lucas
 */

@Component
@RequiredArgsConstructor
public class DispatchOrderRepositoryAdapter implements DispatchOrderRepository {
    private final DispatchOrderJpaRepository jpaRepository;

    @Override
    public DispatchOrder save(DispatchOrder order) {
        return toDomain(jpaRepository.saveAndFlush(toEntity(order)));
    }

    private DispatchOrderEntity toEntity(DispatchOrder d) {
        var e = new DispatchOrderEntity();
        e.setId(d.getId());
        e.setSiloId(d.getSiloId().value());
        e.setProductionLineCode(d.getProductionLineCode().value());
        e.setRequestedQuantityAmount(d.getRequestedQuantity().amount());
        e.setRequestedQuantityUnit(d.getRequestedQuantity().unit());
        e.setDispatchStatus(d.getDispatchStatus());
        e.setRequestedAt(d.getRequestedAt());
        e.setCreatedAt(d.getCreatedAt());
        e.setUpdatedAt(d.getUpdatedAt());
        return e;
    }


    private DispatchOrder toDomain(DispatchOrderEntity e) {
        return DispatchOrder.rehydrate(
                e.getId(),
                new SiloId(e.getSiloId()),
                new ProductionLineCode(e.getProductionLineCode()),
                new MaterialQuantity(e.getRequestedQuantityAmount(), e.getRequestedQuantityUnit()),
                e.getDispatchStatus(),
                e.getRequestedAt(),
                e.getCreatedAt(),
                e.getUpdatedAt()
        );
    }
}