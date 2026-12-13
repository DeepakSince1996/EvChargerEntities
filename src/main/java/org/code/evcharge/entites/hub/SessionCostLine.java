package org.code.evcharge.entites.hub;

import code.document.annotation.Doc;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
import lombok.Getter;
import lombok.Setter;

import org.code.evcharge.entites.CreatedEntity;
import org.code.evcharge.enums.ComponentType;
import org.code.evcharge.enums.PeriodLabel;
import org.hibernate.annotations.Immutable;

@Entity
@Table(name = "session_cost_line")
@Doc(name = "session_cost_line", description = "Append-only itemized session price breakdown by component and billing period.")
@Getter
@Setter
@Immutable
public class SessionCostLine extends CreatedEntity {
    @Doc(nullable = false, description = "Same-schema reference to ChargingSession for session.")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "session_id", nullable = false)
    private ChargingSession session;

    @Doc(nullable = true, description = "Same-schema reference to TariffComponent for tariff component.")
    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "tariff_component_id", nullable = true)
    private TariffComponent tariffComponent;

    @Doc(nullable = false, enumClass = ComponentType.class, description = "Component type.")
    @Enumerated(EnumType.STRING)
    @Column(name = "component_type", nullable = false, length = 12)
    private ComponentType componentType;

    @Doc(nullable = true, enumClass = PeriodLabel.class, description = "Period label.")
    @Enumerated(EnumType.STRING)
    @Column(name = "period_label", nullable = true, length = 14)
    private PeriodLabel periodLabel;

    @Doc(nullable = false, description = "Quantity.")
    @Column(name = "quantity", nullable = false, precision = 12, scale = 4)
    private BigDecimal quantity;

    @Doc(nullable = false, lengthMax = 10, description = "Unit.")
    @Column(name = "unit", nullable = false, length = 10)
    private String unit;

    @Doc(nullable = false, description = "Unit price.")
    @Column(name = "unit_price", nullable = false, precision = 12, scale = 4)
    private BigDecimal unitPrice;

    @Doc(nullable = false, description = "Amount.")
    @Column(name = "amount", nullable = false, precision = 12, scale = 2)
    private BigDecimal amount;

    @Doc(nullable = true, description = "From ts timestamp in UTC.")
    @Column(name = "from_ts", nullable = true, columnDefinition = "timestamptz")
    private Instant fromTs;

    @Doc(nullable = true, description = "To ts timestamp in UTC.")
    @Column(name = "to_ts", nullable = true, columnDefinition = "timestamptz")
    private Instant toTs;
}
