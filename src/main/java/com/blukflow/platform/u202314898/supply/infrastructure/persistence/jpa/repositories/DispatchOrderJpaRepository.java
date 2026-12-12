package com.blukflow.platform.u202314898.supply.infrastructure.persistence.jpa.repositories;

import com.blukflow.platform.u202314898.supply.infrastructure.persistence.jpa.entities.DispatchOrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * JPA repository for providing CRUD operations and query methods.
 *
 * @author Mathias Joaquin Acuache Lucas
 */

public interface DispatchOrderJpaRepository extends JpaRepository<DispatchOrderEntity, Long> {
}
