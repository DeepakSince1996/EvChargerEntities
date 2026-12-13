package org.code.evcharge.entites;

import code.document.annotation.Doc;
import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Version;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.SQLRestriction;

import java.time.Instant;
import java.util.UUID;

@MappedSuperclass
@SQLRestriction("deleted_at is null")
@Getter
@Setter
public abstract class AuditedEntity extends CreatedEntity {
    @Doc(autoGenerate = true, description = "Last managed update time in UTC.")
    @Column(name = "updated_at", columnDefinition = "timestamptz")
    private Instant updatedAt;

    @Doc(description = "Logical user reference for the last updater.")
    @Column(name = "updated_by")
    private UUID updatedBy;

    @Doc(nullable = false, autoGenerate = true, editable = false,
            description = "Optimistic-lock version managed by JPA.")
    @Version
    @Column(name = "row_version", nullable = false)
    private Integer rowVersion;

    @Doc(description = "Soft-delete timestamp; non-null rows are excluded from Hibernate reads.")
    @Column(name = "deleted_at", columnDefinition = "timestamptz")
    private Instant deletedAt;

    @PreUpdate
    protected void recordUpdate() {
        updatedAt = Instant.now();
    }
}
