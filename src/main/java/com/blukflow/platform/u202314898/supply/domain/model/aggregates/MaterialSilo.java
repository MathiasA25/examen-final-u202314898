package com.blukflow.platform.u202314898.supply.domain.model.aggregates;

import com.blukflow.platform.u202314898.shared.domain.model.aggregates.AuditableAbstractAggregateRoot;

import com.blukflow.platform.u202314898.shared.domain.result.Result;
import com.blukflow.platform.u202314898.shared.domain.valueobjects.MaterialQuantity;
import com.blukflow.platform.u202314898.supply.domain.model.valueobjects.LocationCode;
import com.blukflow.platform.u202314898.supply.domain.model.valueobjects.SiloCode;
import com.blukflow.platform.u202314898.supply.domain.model.valueobjects.SiloStatus;

import lombok.Getter;
import java.time.Instant;

/**

 * Aggregate Root for a raw material silo with runtime status and discharge-point exclusivity.

 * @author Mathias Joaquin Acuache Lucas

 */

@Getter

public class MaterialSilo extends AuditableAbstractAggregateRoot {

    private final Long id;
    private final SiloCode siloCode;
    private final LocationCode locationCode;
    private MaterialQuantity availableQuantity;
    private Long activeOrderId;
    private final Long version;


    public MaterialSilo(SiloCode siloCode, LocationCode locationCode, MaterialQuantity availableQuantity) {
        if (siloCode == null) throw new IllegalArgumentException("silo.code.invalid");
        if (locationCode == null) throw new IllegalArgumentException("silo.location.required");
        if (availableQuantity == null) throw new IllegalArgumentException("quantity.required");
        this.id = null;
        this.siloCode = siloCode;
        this.locationCode = locationCode;
        this.availableQuantity = availableQuantity;
        this.activeOrderId = null;
        this.version = null;

    }



    private MaterialSilo(Long id, SiloCode siloCode, LocationCode locationCode,
                         MaterialQuantity availableQuantity, Long activeOrderId,
                         Long version, Instant createdAt, Instant updatedAt) {
        this.id = id;
        this.siloCode = siloCode;
        this.locationCode = locationCode;
        this.availableQuantity = availableQuantity;
        this.activeOrderId = activeOrderId;
        this.version = version;
        applyAuditMetadata(createdAt, updatedAt);

    }



    /** Reconstructs an existing silo preserving its original optimistic-locking version. */

    public static MaterialSilo rehydrate(Long id, SiloCode siloCode, LocationCode locationCode,
                                         MaterialQuantity availableQuantity, Long activeOrderId,
                                         Long version, Instant createdAt, Instant updatedAt) {
        return new MaterialSilo(id, siloCode, locationCode, availableQuantity, activeOrderId, version, createdAt, updatedAt);
    }



    /** Computes AVAILABLE when availableQuantity > 0 and activeOrderId is null; UNAVAILABLE otherwise. */

    public SiloStatus getSiloStatus() {
        return (availableQuantity.isPositive() && activeOrderId == null)
                ? SiloStatus.AVAILABLE : SiloStatus.UNAVAILABLE;
    }



    /** Returns true only when the silo is AVAILABLE for dispatch. */

    public boolean isEligibleForDispatch() {
        return getSiloStatus() == SiloStatus.AVAILABLE;
    }



    /** Checks event idempotency against the active order identifier. */
    public boolean hasProcessedOrder(Long orderId) {
        return orderId != null && orderId.equals(activeOrderId);
    }



    /** Validates dispatch rules in strict order: 409 unavailable -> 422 unit -> 422 insufficient quantity. */

    public Result<Void> validateDispatchEligibility(MaterialQuantity requested) {
        if (!isEligibleForDispatch()) return Result.failure("silo.unavailable", Result.ErrorType.CONFLICT);
        if (requested == null || !availableQuantity.hasSameUnit(requested))
            return Result.failure("silo.unit.mismatch", Result.ErrorType.UNPROCESSABLE_ENTITY);
        if (!availableQuantity.canCover(requested))
            return Result.failure("silo.quantity.insufficient", Result.ErrorType.UNPROCESSABLE_ENTITY);
        return Result.success(null);

    }


    public Result<Void> assignOrder(Long orderId, MaterialQuantity requested) {
        if (orderId == null || orderId <= 0) return Result.failure("order.silo.id.invalid", Result.ErrorType.BAD_REQUEST);
        Result<Void> check = validateDispatchEligibility(requested);
        if (check.isFailure()) return check;
        this.availableQuantity = this.availableQuantity.subtract(requested);
        this.activeOrderId = orderId;
        return Result.success(null);
    }

}
