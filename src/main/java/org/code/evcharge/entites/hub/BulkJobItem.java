package org.code.evcharge.entites.hub;

import code.document.annotation.Doc;
import jakarta.persistence.*;
import java.time.Instant;
import lombok.Getter;
import lombok.Setter;

import org.code.evcharge.entites.UuidEntity;
import org.code.evcharge.enums.BulkItemStatus;

@Entity
@Table(name = "bulk_job_item")
@Doc(name = "bulk_job_item", description = "The outcome of one item in a bulk operation, including retryable failure information.")
@Getter
@Setter
public class BulkJobItem extends UuidEntity {
    @Doc(nullable = false, description = "Same-schema reference to BulkJob for bulk job.")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "bulk_job_id", nullable = false)
    private BulkJob bulkJob;

    @Doc(nullable = false, lengthMax = 30, description = "Target type.")
    @Column(name = "target_type", nullable = false, length = 30)
    private String targetType;

    @Doc(nullable = false, lengthMax = 100, description = "Target ref.")
    @Column(name = "target_ref", nullable = false, length = 100)
    private String targetRef;

    @Doc(nullable = false, enumClass = BulkItemStatus.class, description = "Status.")
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 7)
    private BulkItemStatus status;

    @Doc(nullable = true, lengthMax = 500, description = "Error message.")
    @Column(name = "error_message", nullable = true, length = 500)
    private String errorMessage;

    @Doc(nullable = true, description = "Processed at timestamp in UTC.")
    @Column(name = "processed_at", nullable = true, columnDefinition = "timestamptz")
    private Instant processedAt;
}
