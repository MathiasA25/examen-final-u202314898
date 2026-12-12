package com.blukflow.platform.u202314898.supply.infrastructure.persistence.jpa.entities;

import com.blukflow.platform.u202314898.shared.domain.valueobjects.QuantityUnit;
import com.blukflow.platform.u202314898.shared.infrastructure.persistence.jpa.model.AuditableModel;
import com.blukflow.platform.u202314898.supply.domain.model.valueobjects.DispatchStatus;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.math.BigDecimal;
import java.time.LocalDateTime;


@Getter @Setter @NoArgsConstructor
@Entity
@Table(name = "dispatch_order")

public class DispatchOrderEntity extends AuditableModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long siloId;

    @Column(nullable = false, length = 10)
    private String productionLineCode;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal requestedQuantityAmount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private QuantityUnit requestedQuantityUnit;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private DispatchStatus dispatchStatus;

    @Column(nullable = false)
    private LocalDateTime requestedAt;

}
