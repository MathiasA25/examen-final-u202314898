package com.blukflow.platform.u202314898.supply.application.internal.eventhandlers;


import com.blukflow.platform.u202314898.supply.domain.model.commands.SeedMaterialSilosCommand;
import com.blukflow.platform.u202314898.supply.domain.services.MaterialSiloCommandService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

/**
 * Event handler that listens for the {@link ApplicationReadyEvent} and triggers the seeding of baseline material silos.
 * This ensures that the necessary data is present in the database when the application starts.
 *
 * @author Mathias Joaquin Acuache Lucas
 */

@Component
@RequiredArgsConstructor
public class ApplicationReadyEventHandler {

    private static final Logger LOGGER = LoggerFactory.getLogger(ApplicationReadyEventHandler.class);
    private final MaterialSiloCommandService siloCommandService;

    @EventListener
    public void on(ApplicationReadyEvent event) {
        LOGGER.info("Seeding baseline material silos if table is empty...");
        siloCommandService.handle(new SeedMaterialSilosCommand());
    }

}