package org.code.evcharge.entites.hub;

import code.document.annotation.Doc;
import com.fasterxml.jackson.databind.JsonNode;
import jakarta.persistence.*;
import java.time.Instant;
import lombok.Getter;
import lombok.Setter;

import org.code.evcharge.entites.AuditedEntity;
import org.code.evcharge.enums.BulkJobStatus;
import org.code.evcharge.enums.BulkJobType;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "bulk_job")
@Doc(name = "bulk_job", description = "An asynchronous multi-item charger operation with progress counters and result file.")
@Getter
@Setter
public class BulkJob extends AuditedEntity {
    @Doc(nullable = false, enumClass = BulkJobType.class, description = "Job type.")
    @Enumerated(EnumType.STRING)
    @Column(name = "job_type", nullable = false, length = 16)
    private BulkJobType jobType;

    @Doc(nullable = true, lengthMax = 500, description = "Input file url.")
    @Column(name = "input_file_url", nullable = true, length = 500)
    private String inputFileUrl;

    @Doc(nullable = true, description = "Parameters.")
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "parameters", nullable = true, columnDefinition = "jsonb")
    private JsonNode parameters;

    @Doc(nullable = false, description = "Total items.")
    @Column(name = "total_items", nullable = false)
    private Integer totalItems;

    @Doc(nullable = false, description = "Success count.")
    @Column(name = "success_count", nullable = false)
    private Integer successCount;

    @Doc(nullable = false, description = "Failure count.")
    @Column(name = "failure_count", nullable = false)
    private Integer failureCount;

    @Doc(nullable = false, enumClass = BulkJobStatus.class, description = "Status.")
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 9)
    private BulkJobStatus status;

    @Doc(nullable = true, lengthMax = 500, description = "Result file url.")
    @Column(name = "result_file_url", nullable = true, length = 500)
    private String resultFileUrl;

    @Doc(nullable = true, description = "Started at timestamp in UTC.")
    @Column(name = "started_at", nullable = true, columnDefinition = "timestamptz")
    private Instant startedAt;

    @Doc(nullable = true, description = "Completed at timestamp in UTC.")
    @Column(name = "completed_at", nullable = true, columnDefinition = "timestamptz")
    private Instant completedAt;
}
