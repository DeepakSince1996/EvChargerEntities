package org.code.evcharge.entites.hub;

import code.document.annotation.Doc;
import jakarta.persistence.*;
import java.time.Instant;
import lombok.Getter;
import lombok.Setter;

import org.code.evcharge.entites.UuidEntity;
import org.code.evcharge.enums.ChargerStatus;
import org.code.evcharge.enums.StatusSource;
import org.hibernate.annotations.Immutable;

@Entity
@Table(name = "charger_status_log")
@Doc(name = "charger_status_log", description = "Append-only history of charger operational status changes for uptime analysis.")
@Getter
@Setter
@Immutable
public class ChargerStatusLog extends UuidEntity {
    @Doc(nullable = false, description = "Same-schema reference to Charger for charger.")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "charger_id", nullable = false)
    private Charger charger;

    @Doc(nullable = false, enumClass = ChargerStatus.class, description = "Status.")
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 11)
    private ChargerStatus status;

    @Doc(nullable = true, enumClass = ChargerStatus.class, description = "Previous status.")
    @Enumerated(EnumType.STRING)
    @Column(name = "previous_status", nullable = true, length = 11)
    private ChargerStatus previousStatus;

    @Doc(nullable = true, lengthMax = 200, description = "Reason.")
    @Column(name = "reason", nullable = true, length = 200)
    private String reason;

    @Doc(nullable = false, enumClass = StatusSource.class, description = "Source.")
    @Enumerated(EnumType.STRING)
    @Column(name = "source", nullable = false, length = 6)
    private StatusSource source;

    @Doc(nullable = false, description = "Occurred at timestamp in UTC.")
    @Column(name = "occurred_at", nullable = false, columnDefinition = "timestamptz")
    private Instant occurredAt;
}
