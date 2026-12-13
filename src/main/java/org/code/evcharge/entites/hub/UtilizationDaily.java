package org.code.evcharge.entites.hub;

import code.document.annotation.Doc;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

import org.code.evcharge.entites.UuidEntity;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "utilization_daily", uniqueConstraints = @UniqueConstraint(name = "uk_utilization_daily_scope", columnNames = {"connector_id", "stat_date"}))
@Doc(name = "utilization_daily", description = "Daily per-connector utilisation, energy and revenue aggregates for dashboards.")
@Getter
@Setter
public class UtilizationDaily extends UuidEntity {
    @Doc(nullable = false, description = "Same-schema reference to Charger for charger.")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "charger_id", nullable = false)
    private Charger charger;

    @Doc(nullable = false, description = "Same-schema reference to Connector for connector.")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "connector_id", nullable = false)
    private Connector connector;

    @Doc(nullable = false, description = "Aggregation date in the hub local timezone.")
    @Column(name = "stat_date", nullable = false)
    private LocalDate statDate;

    @Doc(nullable = false, description = "Sessions count.")
    @Column(name = "sessions_count", nullable = false)
    private Integer sessionsCount;

    @Doc(nullable = false, description = "Energy delivered in kWh.")
    @Column(name = "energy_kwh", nullable = false, precision = 12, scale = 3)
    private BigDecimal energyKwh;

    @Doc(nullable = false, description = "Charging minutes.")
    @Column(name = "charging_minutes", nullable = false)
    private Integer chargingMinutes;

    @Doc(nullable = false, description = "Occupied minutes.")
    @Column(name = "occupied_minutes", nullable = false)
    private Integer occupiedMinutes;

    @Doc(nullable = true, description = "Available minutes.")
    @Column(name = "available_minutes", nullable = true)
    private Integer availableMinutes;

    @Doc(nullable = true, description = "Offline minutes.")
    @Column(name = "offline_minutes", nullable = true)
    private Integer offlineMinutes;

    @Doc(nullable = true, description = "Faulted minutes.")
    @Column(name = "faulted_minutes", nullable = true)
    private Integer faultedMinutes;

    @Doc(nullable = true, description = "Occupied minutes divided by total minutes, multiplied by 100.")
    @Column(name = "utilization_pct", nullable = true, precision = 5, scale = 2)
    private BigDecimal utilizationPct;

    @Doc(nullable = true, description = "Revenue amount.")
    @Column(name = "revenue_amount", nullable = true, precision = 14, scale = 2)
    private BigDecimal revenueAmount;
}
