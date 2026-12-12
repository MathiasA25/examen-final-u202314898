package com.blukflow.platform.u202314898.supply.domain.services;

import com.blukflow.platform.u202314898.supply.domain.model.commands.SeedMaterialSilosCommand;

/** Command service contract for material silos. @author Mathias Joaquin Acuache Lucas */
public interface MaterialSiloCommandService {
    void handle(SeedMaterialSilosCommand command);
}

