package org.code.evcharge.entites.hub;

import code.document.annotation.Doc;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;
import lombok.Getter;
import lombok.Setter;

import org.code.evcharge.entites.UuidEntity;
import org.code.evcharge.enums.DiagStatus;

@Entity
@Table(name = "diagnostics_request")
@Doc(name = "diagnostics_request", description = "A request for a charger to upload diagnostic logs for a selected time range.")
@Getter
@Setter
public class DiagnosticsRequest extends UuidEntity {
    @Doc(nullable = false, description = "Same-schema reference to Charger for charger.")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "charger_id", nullable = false)
    private Charger charger;

    @Doc(nullable = true, lengthMax = 30, description = "Log type.")
    @Column(name = "log_type", nullable = true, length = 30)
    private String logType;

    @Doc(nullable = true, description = "Start time timestamp in UTC.")
    @Column(name = "start_time", nullable = true, columnDefinition = "timestamptz")
    private Instant startTime;

    @Doc(nullable = true, description = "Stop time timestamp in UTC.")
    @Column(name = "stop_time", nullable = true, columnDefinition = "timestamptz")
    private Instant stopTime;

    @Doc(nullable = true, lengthMax = 500, description = "File url.")
    @Column(name = "file_url", nullable = true, length = 500)
    private String fileUrl;

    @Doc(nullable = false, enumClass = DiagStatus.class, description = "Status.")
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 9)
    private DiagStatus status;

    @Doc(nullable = true, description = "Logical actor reference for requested by; no cross-service database foreign key.")
    @Column(name = "requested_by", nullable = true)
    private UUID requestedBy;

    @Doc(nullable = false, description = "Requested at timestamp in UTC.")
    @Column(name = "requested_at", nullable = false, columnDefinition = "timestamptz")
    private Instant requestedAt;

    @Doc(nullable = true, description = "Completed at timestamp in UTC.")
    @Column(name = "completed_at", nullable = true, columnDefinition = "timestamptz")
    private Instant completedAt;
}
