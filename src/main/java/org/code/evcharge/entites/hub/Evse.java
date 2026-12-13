package org.code.evcharge.entites.hub;

import code.document.annotation.Doc;
import jakarta.persistence.*;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

import org.code.evcharge.entites.AuditedEntity;
import org.code.evcharge.enums.ConnectorStatus;

@Entity
@Table(name = "evse", uniqueConstraints = @UniqueConstraint(name = "uk_evse_scope", columnNames = {"charger_id", "evse_number"}))
@Doc(name = "evse", description = "An independently controllable outlet of a charger that can charge one vehicle at a time.")
@Getter
@Setter
public class Evse extends AuditedEntity {
    @Doc(nullable = false, description = "Same-schema reference to Charger for charger.")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "charger_id", nullable = false)
    private Charger charger;

    @Doc(nullable = false, description = "Evse number.")
    @Column(name = "evse_number", nullable = false)
    private Short evseNumber;

    @Doc(nullable = true, unique = true, lengthMax = 48, description = "Evse uid.")
    @Column(name = "evse_uid", nullable = true, unique = true, length = 48)
    private String evseUid;

    @Doc(nullable = true, description = "Max power kw.")
    @Column(name = "max_power_kw", nullable = true, precision = 8, scale = 2)
    private BigDecimal maxPowerKw;

    @Doc(nullable = false, enumClass = ConnectorStatus.class, description = "Status.")
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 14)
    private ConnectorStatus status;

    @Doc(nullable = true, lengthMax = 30, description = "Physical reference.")
    @Column(name = "physical_reference", nullable = true, length = 30)
    private String physicalReference;
}
