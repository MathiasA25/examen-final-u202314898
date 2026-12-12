package com.blukflow.platform.u202314898.supply.infrastructure.persistence.jpa.adapters;

import com.blukflow.platform.u202314898.shared.domain.valueobjects.MaterialQuantity;
import com.blukflow.platform.u202314898.supply.domain.model.aggregates.MaterialSilo;
import com.blukflow.platform.u202314898.supply.domain.model.valueobjects.LocationCode;
import com.blukflow.platform.u202314898.supply.domain.model.valueobjects.SiloCode;
import com.blukflow.platform.u202314898.supply.domain.repositories.MaterialSiloRepository;
import com.blukflow.platform.u202314898.supply.infrastructure.persistence.jpa.entities.MaterialSiloEntity;
import com.blukflow.platform.u202314898.supply.infrastructure.persistence.jpa.repositories.MaterialSiloJpaRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Optional;


/** Persistence adapter preserving original version for Optimistic Locking.
 * @author Mathias Joaquin Acuache Lucas
 *
 * */

@Component
@RequiredArgsConstructor
public class MaterialSiloRepositoryAdapter implements MaterialSiloRepository {
    private final MaterialSiloJpaRepository jpaRepository;

    @Override
    public MaterialSilo save(MaterialSilo silo) {
        return toDomain(jpaRepository.saveAndFlush(toEntity(silo)));
    }



    @Override
    public List<MaterialSilo> findAll() {
        return jpaRepository.findAll().stream().map(this::toDomain).toList();
    }

    @Override
    public Optional<MaterialSilo> findById(Long id) {
        return jpaRepository.findById(id).map(this::toDomain);
    }



    @Override
    public long count() {
        return jpaRepository.count();
    }



    private MaterialSiloEntity toEntity(MaterialSilo d) {
        var e = new MaterialSiloEntity();
        e.setId(d.getId());
        e.setSiloCode(d.getSiloCode().value());
        e.setLocationCode(d.getLocationCode().value());
        e.setAvailableQuantityAmount(d.getAvailableQuantity().amount());
        e.setAvailableQuantityUnit(d.getAvailableQuantity().unit());
        e.setActiveOrderId(d.getActiveOrderId());
        e.setVersion(d.getVersion());
        e.setCreatedAt(d.getCreatedAt());
        e.setUpdatedAt(d.getUpdatedAt());
        return e;
    }



    private MaterialSilo toDomain(MaterialSiloEntity e) {
        return MaterialSilo.rehydrate(
                e.getId(),
                new SiloCode(e.getSiloCode()),
                new LocationCode(e.getLocationCode()),
                new MaterialQuantity(e.getAvailableQuantityAmount(), e.getAvailableQuantityUnit()),
                e.getActiveOrderId(),
                e.getVersion(),
                e.getCreatedAt(),
                e.getUpdatedAt()
        );
    }
}
