package org.code.evcharge.entites.hub;

import code.document.annotation.Doc;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.UUID;
import lombok.Getter;
import lombok.Setter;

import org.code.evcharge.entites.AuditedEntity;
import org.code.evcharge.enums.PeriodLabel;
import org.code.evcharge.enums.SupplyType;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "tariff_restriction")
@Doc(name = "tariff_restriction", description = "Time, date, quantity, power and hardware conditions controlling a tariff component.")
@Getter
@Setter
public class TariffRestriction extends AuditedEntity {
    @Doc(nullable = false, description = "Same-schema reference to TariffComponent for tariff component.")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "tariff_component_id", nullable = false)
    private TariffComponent tariffComponent;

    @Doc(nullable = true, description = "Applicable ISO weekdays, each in the range 1 through 7.")
    @JdbcTypeCode(SqlTypes.ARRAY)
    @Column(name = "days_of_week", nullable = true, columnDefinition = "smallint[]")
    private Short[] daysOfWeek;

    @Doc(nullable = true, description = "Start time.")
    @Column(name = "start_time", nullable = true)
    private LocalTime startTime;

    @Doc(nullable = true, description = "End time.")
    @Column(name = "end_time", nullable = true)
    private LocalTime endTime;

    @Doc(nullable = true, description = "Start date date.")
    @Column(name = "start_date", nullable = true)
    private LocalDate startDate;

    @Doc(nullable = true, description = "End date date.")
    @Column(name = "end_date", nullable = true)
    private LocalDate endDate;

    @Doc(nullable = true, enumClass = PeriodLabel.class, description = "Period label.")
    @Enumerated(EnumType.STRING)
    @Column(name = "period_label", nullable = true, length = 14)
    private PeriodLabel periodLabel;

    @Doc(nullable = true, description = "Min kwh.")
    @Column(name = "min_kwh", nullable = true, precision = 10, scale = 3)
    private BigDecimal minKwh;

    @Doc(nullable = true, description = "Max kwh.")
    @Column(name = "max_kwh", nullable = true, precision = 10, scale = 3)
    private BigDecimal maxKwh;

    @Doc(nullable = true, description = "Min duration min.")
    @Column(name = "min_duration_min", nullable = true)
    private Integer minDurationMin;

    @Doc(nullable = true, description = "Max duration min.")
    @Column(name = "max_duration_min", nullable = true)
    private Integer maxDurationMin;

    @Doc(nullable = true, description = "Min power kw.")
    @Column(name = "min_power_kw", nullable = true, precision = 8, scale = 2)
    private BigDecimal minPowerKw;

    @Doc(nullable = true, description = "Max power kw.")
    @Column(name = "max_power_kw", nullable = true, precision = 8, scale = 2)
    private BigDecimal maxPowerKw;

    @Doc(nullable = true, enumClass = SupplyType.class, description = "Supply type.")
    @Enumerated(EnumType.STRING)
    @Column(name = "supply_type", nullable = true, length = 5)
    private SupplyType supplyType;

    @Doc(nullable = true, description = "Logical reference to ev_sys.connector_type; no database foreign key.")
    @Column(name = "connector_type_id", nullable = true)
    private UUID connectorTypeId;
}
