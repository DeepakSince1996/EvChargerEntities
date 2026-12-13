package org.code.evcharge.entites.hub;

import code.document.annotation.Doc;
import jakarta.persistence.*;
import java.time.Instant;
import lombok.Getter;
import lombok.Setter;

import org.code.evcharge.entites.UuidEntity;
import org.code.evcharge.enums.ConnectorStatus;
import org.hibernate.annotations.Immutable;

@Entity
@Table(name = "connector_status_log")
@Doc(name = "connector_status_log", description = "Append-only connector status notifications and OCPP error history.")
@Getter
@Setter
@Immutable
public class ConnectorStatusLog extends UuidEntity {
    @Doc(nullable = false, description = "Same-schema reference to Connector for connector.")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "connector_id", nullable = false)
    private Connector connector;

    @Doc(nullable = false, enumClass = ConnectorStatus.class, description = "Status.")
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 14)
    private ConnectorStatus status;

    @Doc(nullable = true, lengthMax = 50, description = "Error code.")
    @Column(name = "error_code", nullable = true, length = 50)
    private String errorCode;

    @Doc(nullable = true, lengthMax = 50, description = "Vendor error code.")
    @Column(name = "vendor_error_code", nullable = true, length = 50)
    private String vendorErrorCode;

    @Doc(nullable = true, lengthMax = 200, description = "Info.")
    @Column(name = "info", nullable = true, length = 200)
    private String info;

    @Doc(nullable = false, description = "Occurred at timestamp in UTC.")
    @Column(name = "occurred_at", nullable = false, columnDefinition = "timestamptz")
    private Instant occurredAt;
}
