package com.blukflow.platform.u202314898.shared.domain.model.aggregates;

import lombok.Getter;

import java.time.Instant;

/**
 * Framework-independent base class for domain Aggregate Roots holding internal audit metadata.
 *
 * @author Mathias Joaquin Acuache Lucas
 */
@Getter
public abstract class AuditableAbstractAggregateRoot {

    private Instant createdAt;
    private Instant updatedAt;

    protected AuditableAbstractAggregateRoot() {
    }

    /**
     * Restores persistence audit timestamps during aggregate rehydration.
     *
     * @param createdAt creation timestamp
     * @param updatedAt last modification timestamp
     */
    protected void applyAuditMetadata(Instant createdAt, Instant updatedAt) {
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }
}

