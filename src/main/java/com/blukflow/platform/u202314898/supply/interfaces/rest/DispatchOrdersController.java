package com.blukflow.platform.u202314898.supply.interfaces.rest;

import com.blukflow.platform.u202314898.shared.domain.result.Result;
import com.blukflow.platform.u202314898.shared.interfaces.rest.resourcese.MessageResource;

import com.blukflow.platform.u202314898.supply.domain.model.aggregates.DispatchOrder;
import com.blukflow.platform.u202314898.supply.domain.services.DispatchOrderCommandService;
import com.blukflow.platform.u202314898.supply.interfaces.rest.resources.CreateDispatchOrderResource;
import com.blukflow.platform.u202314898.supply.interfaces.rest.resources.DispatchOrderResource;
import com.blukflow.platform.u202314898.supply.interfaces.rest.transform.CreateDispatchOrderCommandFromResourceAssembler;
import com.blukflow.platform.u202314898.supply.interfaces.rest.transform.DispatchOrderResourceFromEntityAssembler;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller for managing dispatch orders, including validation, persistence, and silo updates.
 *
 * @author Mathias Joaquin Acuache Lucas
 */
@RestController
@RequestMapping(value = "/api/v1/dispatch-orders", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Dispatch Orders", description = "Endpoints for registering raw material dispatch orders")
@RequiredArgsConstructor
public class DispatchOrdersController {
    private final DispatchOrderCommandService orderCommandService;
    private final MessageSource messageSource;

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    @Operation(summary = "Register a dispatch order", description = "Validates silo eligibility, unit and quantity; persists the order and updates the silo atomically.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Dispatch order created", content = @Content(schema = @Schema(implementation = DispatchOrderResource.class))),
            @ApiResponse(responseCode = "400", description = "Invalid input data, future date, or non-positive quantity", content = @Content(schema = @Schema(implementation = MessageResource.class))),
            @ApiResponse(responseCode = "404", description = "Material silo not found", content = @Content(schema = @Schema(implementation = MessageResource.class))),
            @ApiResponse(responseCode = "409", description = "Material silo unavailable or concurrency conflict", content = @Content(schema = @Schema(implementation = MessageResource.class))),
            @ApiResponse(responseCode = "422", description = "Unit mismatch or insufficient available quantity", content = @Content(schema = @Schema(implementation = MessageResource.class))),
            @ApiResponse(responseCode = "500", description = "Unexpected internal server error", content = @Content(schema = @Schema(implementation = MessageResource.class)))
    })

    public ResponseEntity<?> createDispatchOrder(@Valid @RequestBody CreateDispatchOrderResource resource) {
        var command = CreateDispatchOrderCommandFromResourceAssembler.toCommandFromResource(resource);
        Result<DispatchOrder> result = orderCommandService.handle(command);

        if (result instanceof Result.Success<DispatchOrder> success) {
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(DispatchOrderResourceFromEntityAssembler.toResourceFromEntity(success.value()));
        }

        var failure = (Result.Failure<DispatchOrder>) result;
        int status = failure.errorType().statusCode();
        String msg = messageSource.getMessage(failure.messageKey(), null, failure.messageKey(), LocaleContextHolder.getLocale());
        return ResponseEntity.status(status).body(new MessageResource(status, msg));

    }

}
