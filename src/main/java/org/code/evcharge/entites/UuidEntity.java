package org.code.evcharge.entites;

import code.document.annotation.Doc;
import jakarta.persistence.Access;
import jakarta.persistence.AccessType;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.PrePersist;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@MappedSuperclass
@Access(AccessType.FIELD)
@Getter
@Setter
public abstract class UuidEntity {
    @Doc(nullable = false, autoGenerate = true, editable = false,
            description = "Application-generated UUID v7 primary key.")
    @Id
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @PrePersist
    protected void assignId() {
        if (id == null) {
            id = UuidV7.generate();
        } else if (id.version() != 7 || id.variant() != 2) {
            throw new IllegalArgumentException("Entity identifier must be an RFC UUID v7.");
        }
    }
}
