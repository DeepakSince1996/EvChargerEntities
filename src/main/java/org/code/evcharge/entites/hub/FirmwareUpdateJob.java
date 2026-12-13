package org.code.evcharge.entites.hub;

import code.document.annotation.Doc;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;
import lombok.Getter;
import lombok.Setter;

import org.code.evcharge.entites.AuditedEntity;
import org.code.evcharge.enums.FirmwareJobStatus;

@Entity
@Table(name = "firmware_update_job")
@Doc(name = "firmware_update_job", description = "A scheduled firmware update for one charger with retries and device-reported progress.")
@Getter
@Setter
public class FirmwareUpdateJob extends AuditedEntity {
    @Doc(nullable = false, description = "Same-schema reference to Charger for charger.")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "charger_id", nullable = false)
    private Charger charger;

    @Doc(nullable = false, description = "Logical reference to ev_sys.firmware_release; no database foreign key.")
    @Column(name = "firmware_release_id", nullable = false)
    private UUID firmwareReleaseId;

    @Doc(nullable = true, lengthMax = 40, description = "From version.")
    @Column(name = "from_version", nullable = true, length = 40)
    private String fromVersion;

    @Doc(nullable = false, lengthMax = 40, description = "To version.")
    @Column(name = "to_version", nullable = false, length = 40)
    private String toVersion;

    @Doc(nullable = false, description = "Scheduled at timestamp in UTC.")
    @Column(name = "scheduled_at", nullable = false, columnDefinition = "timestamptz")
    private Instant scheduledAt;

    @Doc(nullable = true, description = "Retries.")
    @Column(name = "retries", nullable = true)
    private Short retries;

    @Doc(nullable = true, description = "Retry interval sec.")
    @Column(name = "retry_interval_sec", nullable = true)
    private Integer retryIntervalSec;

    @Doc(nullable = false, enumClass = FirmwareJobStatus.class, description = "Status.")
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 11)
    private FirmwareJobStatus status;

    @Doc(nullable = true, description = "Last status at timestamp in UTC.")
    @Column(name = "last_status_at", nullable = true, columnDefinition = "timestamptz")
    private Instant lastStatusAt;

    @Doc(nullable = true, lengthMax = 300, description = "Failure reason.")
    @Column(name = "failure_reason", nullable = true, length = 300)
    private String failureReason;

    @Doc(nullable = true, description = "Same-schema reference to BulkJob for bulk job.")
    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "bulk_job_id", nullable = true)
    private BulkJob bulkJob;
}
