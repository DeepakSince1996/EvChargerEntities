package org.code.evcharge.entites;

import code.document.annotation.Doc;
import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.PrePersist;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@MappedSuperclass
@Getter
@Setter
public abstract class CreatedEntity extends UuidEntity {
    @Doc(nullable = false, autoGenerate = true, editable = false,
            description = "Row creation time in UTC.")
    @Column(name = "created_at", nullable = false, updatable = false,
            columnDefinition = "timestamptz default now()")
    private Instant createdAt;

    @Doc(description = "Logical user reference for the creator; null for system actions.")
    @Column(name = "created_by", updatable = false)
    private UUID createdBy;

    @PrePersist
    protected void recordCreation() {
        if (createdAt == null) {
            createdAt = Instant.now();
        }
    }
}
