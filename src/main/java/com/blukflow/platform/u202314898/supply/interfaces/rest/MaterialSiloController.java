package com.blukflow.platform.u202314898.supply.interfaces.rest;

import com.blukflow.platform.u202314898.supply.domain.model.queries.GetAllMaterialSilosQuery;
import com.blukflow.platform.u202314898.supply.domain.services.MaterialSiloQueryService;
import com.blukflow.platform.u202314898.supply.interfaces.rest.resources.MaterialSiloResource;
import com.blukflow.platform.u202314898.supply.interfaces.rest.transform.MaterialSiloResourceFromEntityAssembler;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;


/**
 * REST controller for managing material silos, providing endpoints to retrieve silo information.
 * @author Mathias Joaquin Acuache Lucas
 */

@RestController
@RequestMapping(value = "/api/v1/material-silos", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Material Silos", description = "Endpoints for querying raw material silos")

@RequiredArgsConstructor
public class MaterialSiloController {
    private final MaterialSiloQueryService siloQueryService;

    @GetMapping
    @Operation(summary = "Get all material silos", description = "Returns all silos with runtime-calculated siloStatus and activeOrderId.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Material silos retrieved successfully"),
            @ApiResponse(responseCode = "500", description = "Unexpected internal server error")

    })

    public ResponseEntity<List<MaterialSiloResource>> getAllMaterialSilos() {
        var resources = siloQueryService.handle(new GetAllMaterialSilosQuery()).stream()
                .map(MaterialSiloResourceFromEntityAssembler::toResourceFromEntity)
                .toList();
        return ResponseEntity.ok(resources);
    }
}