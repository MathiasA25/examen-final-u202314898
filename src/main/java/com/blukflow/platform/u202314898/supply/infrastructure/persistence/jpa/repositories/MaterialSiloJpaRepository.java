package com.blukflow.platform.u202314898.supply.infrastructure.persistence.jpa.repositories;

import com.blukflow.platform.u202314898.supply.infrastructure.persistence.jpa.entities.MaterialSiloEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * JPA repository for MaterialSiloEntity. This interface extends JpaRepository to provide CRUD operations and query methods for MaterialSiloEntity.
 * @author Mathias Joaquin Acuache Lucas
 */

public interface MaterialSiloJpaRepository extends JpaRepository<MaterialSiloEntity, Long> {
}
