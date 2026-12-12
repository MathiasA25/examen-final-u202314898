package com.blukflow.platform.u202314898.supply.domain.services;

import com.blukflow.platform.u202314898.supply.domain.model.aggregates.MaterialSilo;
import com.blukflow.platform.u202314898.supply.domain.model.queries.GetAllMaterialSilosQuery;

import java.util.List;

/** Query service contract for material silos. @author Mathias Joaquin Acuache Lucas */
public interface MaterialSiloQueryService {
    List<MaterialSilo> handle(GetAllMaterialSilosQuery query);
}
