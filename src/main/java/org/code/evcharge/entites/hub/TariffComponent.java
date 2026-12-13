package org.code.evcharge.entites.hub;

import code.document.annotation.Doc;
import jakarta.persistence.*;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

import org.code.evcharge.entites.AuditedEntity;
import org.code.evcharge.enums.ComponentType;

@Entity
@Table(name = "tariff_component")
@Doc(name = "tariff_component", description = "A price element for energy, time, SoC, flat, idle, parking or reservation charging.")
@Getter
@Setter
public class TariffComponent extends AuditedEntity {
    @Doc(nullable = false, description = "Same-schema reference to Tariff for tariff.")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "tariff_id", nullable = false)
    private Tariff tariff;

    @Doc(nullable = false, enumClass = ComponentType.class, description = "Component type.")
    @Enumerated(EnumType.STRING)
    @Column(name = "component_type", nullable = false, length = 12)
    private ComponentType componentType;

    @Doc(nullable = false, description = "Unit price.")
    @Column(name = "unit_price", nullable = false, precision = 12, scale = 4)
    private BigDecimal unitPrice;

    @Doc(nullable = true, description = "Billing increment for the component quantity.")
    @Column(name = "step_size", nullable = true, precision = 10, scale = 3)
    private BigDecimal stepSize;

    @Doc(nullable = true, description = "Free minutes before idle or parking charges begin.")
    @Column(name = "grace_period_min", nullable = true)
    private Short gracePeriodMin;

    @Doc(nullable = true, description = "Min quantity.")
    @Column(name = "min_quantity", nullable = true, precision = 10, scale = 3)
    private BigDecimal minQuantity;

    @Doc(nullable = true, description = "Max quantity.")
    @Column(name = "max_quantity", nullable = true, precision = 10, scale = 3)
    private BigDecimal maxQuantity;

    @Doc(nullable = true, description = "Cap amount.")
    @Column(name = "cap_amount", nullable = true, precision = 12, scale = 2)
    private BigDecimal capAmount;

    @Doc(nullable = false, description = "Evaluation order of the tariff component.")
    @Column(name = "sequence", nullable = false)
    private Short sequence;
}
