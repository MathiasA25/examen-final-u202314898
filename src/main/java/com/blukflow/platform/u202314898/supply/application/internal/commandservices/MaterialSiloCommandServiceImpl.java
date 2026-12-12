package com.blukflow.platform.u202314898.supply.application.internal.commandservices;

import com.blukflow.platform.u202314898.shared.domain.valueobjects.MaterialQuantity;
import com.blukflow.platform.u202314898.shared.domain.valueobjects.QuantityUnit;
import com.blukflow.platform.u202314898.supply.domain.model.aggregates.MaterialSilo;
import com.blukflow.platform.u202314898.supply.domain.model.commands.SeedMaterialSilosCommand;
import com.blukflow.platform.u202314898.supply.domain.model.valueobjects.LocationCode;
import com.blukflow.platform.u202314898.supply.domain.model.valueobjects.SiloCode;
import com.blukflow.platform.u202314898.supply.domain.repositories.MaterialSiloRepository;
import com.blukflow.platform.u202314898.supply.domain.services.MaterialSiloCommandService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;



/** Command service seeding initial material silos when the table is empty.
 * @author Mathias Joaquin Acuache Lucas
 *
 * */

@Service
@RequiredArgsConstructor

public class MaterialSiloCommandServiceImpl implements MaterialSiloCommandService {
    private final MaterialSiloRepository siloRepository;

    @Override
    @Transactional
    public void handle(SeedMaterialSilosCommand command) {
        if (siloRepository.count() > 0) return;
        List.of(
                new MaterialSilo(new SiloCode("BF-530001"), new LocationCode("PLT01"), new MaterialQuantity(new BigDecimal("18000"), QuantityUnit.KG)),
                new MaterialSilo(new SiloCode("BF-530002"), new LocationCode("PLT02"), new MaterialQuantity(new BigDecimal("62.5"), QuantityUnit.TON)),
                new MaterialSilo(new SiloCode("BF-530003"), new LocationCode("PLT03"), new MaterialQuantity(BigDecimal.ZERO, QuantityUnit.KG)),
                new MaterialSilo(new SiloCode("BF-530004"), new LocationCode("PLT04"), new MaterialQuantity(new BigDecimal("8750.25"), QuantityUnit.KG))
        ).forEach(siloRepository::save);
    }
}