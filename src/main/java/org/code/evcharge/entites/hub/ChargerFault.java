package org.code.evcharge.entites.hub;

import code.document.annotation.Doc;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;
import lombok.Getter;
import lombok.Setter;

import org.code.evcharge.entites.AuditedEntity;
import org.code.evcharge.enums.FaultSeverity;
import org.code.evcharge.enums.FaultStatus;

@Entity
@Table(name = "charger_fault")
@Doc(name = "charger_fault", description = "A reported hardware fault with severity, resolution lifecycle and support ticket reference.")
@Getter
@Setter
public class ChargerFault extends AuditedEntity {
    @Doc(nullable = false, description = "Same-schema reference to Charger for charger.")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "charger_id", nullable = false)
    private Charger charger;

    @Doc(nullable = true, description = "Same-schema reference to Evse for evse.")
    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "evse_id", nullable = true)
    private Evse evse;

    @Doc(nullable = true, description = "Same-schema reference to Connector for connector.")
    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "connector_id", nullable = true)
    private Connector connector;

    @Doc(nullable = false, lengthMax = 50, description = "Error code.")
    @Column(name = "error_code", nullable = false, length = 50)
    private String errorCode;

    @Doc(nullable = true, lengthMax = 60, description = "Vendor id.")
    @Column(name = "vendor_id", nullable = true, length = 60)
    private String vendorId;

    @Doc(nullable = true, lengthMax = 50, description = "Vendor error code.")
    @Column(name = "vendor_error_code", nullable = true, length = 50)
    private String vendorErrorCode;

    @Doc(nullable = true, lengthMax = 500, description = "Info.")
    @Column(name = "info", nullable = true, length = 500)
    private String info;

    @Doc(nullable = false, enumClass = FaultSeverity.class, description = "Severity.")
    @Enumerated(EnumType.STRING)
    @Column(name = "severity", nullable = false, length = 8)
    private FaultSeverity severity;

    @Doc(nullable = false, enumClass = FaultStatus.class, description = "Status.")
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 12)
    private FaultStatus status;

    @Doc(nullable = false, description = "Occurred at timestamp in UTC.")
    @Column(name = "occurred_at", nullable = false, columnDefinition = "timestamptz")
    private Instant occurredAt;

    @Doc(nullable = true, description = "Cleared at timestamp in UTC.")
    @Column(name = "cleared_at", nullable = true, columnDefinition = "timestamptz")
    private Instant clearedAt;

    @Doc(nullable = true, description = "Logical actor reference for acknowledged by; no cross-service database foreign key.")
    @Column(name = "acknowledged_by", nullable = true)
    private UUID acknowledgedBy;

    @Doc(nullable = true, description = "Resolution notes.")
    @Column(name = "resolution_notes", nullable = true, columnDefinition = "text")
    private String resolutionNotes;

    @Doc(nullable = true, lengthMax = 40, description = "Logical reference to a support-service ticket.")
    @Column(name = "support_ticket_ref", nullable = true, length = 40)
    private String supportTicketRef;
}
