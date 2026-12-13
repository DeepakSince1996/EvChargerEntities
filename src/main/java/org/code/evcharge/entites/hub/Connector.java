package org.code.evcharge.entites.hub;

import code.document.annotation.Doc;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;
import lombok.Getter;
import lombok.Setter;

import org.code.evcharge.entites.AuditedEntity;
import org.code.evcharge.enums.ConnectorFormat;
import org.code.evcharge.enums.ConnectorStatus;

@Entity
@Table(name = "connector", uniqueConstraints = @UniqueConstraint(name = "uk_connector_scope", columnNames = {"evse_id", "connector_number"}))
@Doc(name = "connector", description = "The physical plug or socket of an EVSE where a charging session takes place.")
@Getter
@Setter
public class Connector extends AuditedEntity {
    @Doc(nullable = false, description = "Same-schema reference to Evse for evse.")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "evse_id", nullable = false)
    private Evse evse;

    @Doc(nullable = false, description = "Connector number.")
    @Column(name = "connector_number", nullable = false)
    private Short connectorNumber;

    @Doc(nullable = false, description = "Logical reference to ev_sys.connector_type; no database foreign key.")
    @Column(name = "connector_type_id", nullable = false)
    private UUID connectorTypeId;

    @Doc(nullable = false, enumClass = ConnectorFormat.class, description = "Connector format.")
    @Enumerated(EnumType.STRING)
    @Column(name = "connector_format", nullable = false, length = 6)
    private ConnectorFormat connectorFormat;

    @Doc(nullable = false, description = "Max power kw.")
    @Column(name = "max_power_kw", nullable = false, precision = 8, scale = 2)
    private BigDecimal maxPowerKw;

    @Doc(nullable = true, description = "Max voltage v.")
    @Column(name = "max_voltage_v", nullable = true)
    private Integer maxVoltageV;

    @Doc(nullable = true, description = "Max current a.")
    @Column(name = "max_current_a", nullable = true)
    private Integer maxCurrentA;

    @Doc(nullable = true, description = "Cable length m.")
    @Column(name = "cable_length_m", nullable = true, precision = 4, scale = 1)
    private BigDecimal cableLengthM;

    @Doc(nullable = false, enumClass = ConnectorStatus.class, description = "Ocpp status.")
    @Enumerated(EnumType.STRING)
    @Column(name = "ocpp_status", nullable = false, length = 14)
    private ConnectorStatus ocppStatus;

    @Doc(nullable = true, description = "Status updated at timestamp in UTC.")
    @Column(name = "status_updated_at", nullable = true, columnDefinition = "timestamptz")
    private Instant statusUpdatedAt;

    @Doc(nullable = true, description = "Same-schema reference to ChargingSession for current session.")
    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "current_session_id", nullable = true)
    private ChargingSession currentSession;

    @Doc(nullable = false, description = "Is enabled.")
    @Column(name = "is_enabled", nullable = false)
    private Boolean isEnabled;
}
