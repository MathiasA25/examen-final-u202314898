package com.blukflow.platform.u202314898.supply.application.internal.queryservices;

import com.blukflow.platform.u202314898.supply.domain.model.aggregates.MaterialSilo;
import com.blukflow.platform.u202314898.supply.domain.model.queries.GetAllMaterialSilosQuery;
import com.blukflow.platform.u202314898.supply.domain.repositories.MaterialSiloRepository;
import com.blukflow.platform.u202314898.supply.domain.services.MaterialSiloQueryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MaterialSiloQueryServiceImpl implements MaterialSiloQueryService {

    private final MaterialSiloRepository siloRepository;
    @Override
    @Transactional(readOnly = true)
    public List<MaterialSilo> handle(GetAllMaterialSilosQuery query) {
        return siloRepository.findAll();
    }

}
