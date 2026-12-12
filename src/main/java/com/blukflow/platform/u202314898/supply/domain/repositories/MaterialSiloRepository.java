package com.blukflow.platform.u202314898.supply.domain.repositories;

import com.blukflow.platform.u202314898.supply.domain.model.aggregates.MaterialSilo;

import java.util.List;
import java.util.Optional;

/** Domain repository port for MaterialSilo. @author Mathias Joaquin Acuache Lucas */

public interface MaterialSiloRepository {
    MaterialSilo save(MaterialSilo silo);
    List<MaterialSilo> findAll();
    Optional<MaterialSilo> findById(Long id);
    long count();
}
