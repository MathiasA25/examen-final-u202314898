package com.blukflow.platform.u202314898.supply.infrastructure.persistence.jpa.entities;

import com.blukflow.platform.u202314898.shared.domain.valueobjects.QuantityUnit;
import com.blukflow.platform.u202314898.shared.infrastructure.persistence.jpa.model.AuditableModel;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.math.BigDecimal;



/** JPA entity for material_silos with Optimistic Locking (@Version).
 * @author Mathias Joaquin Acuache Lucas
 * */

@Getter @Setter @NoArgsConstructor
@Entity
@Table(name = "material_silo")

public class MaterialSiloEntity extends AuditableModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 20)
    private String siloCode;

    @Column(nullable = false, length = 50)
    private String locationCode;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal availableQuantityAmount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private QuantityUnit availableQuantityUnit;

    @Column
    private Long activeOrderId;

    @Version
    @Column(nullable = false)
    private Long version;

}