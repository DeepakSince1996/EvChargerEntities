package org.code.evcharge.entites.hub;

import code.document.annotation.Doc;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;
import lombok.Getter;
import lombok.Setter;

import org.code.evcharge.entites.UuidEntity;
import org.code.evcharge.enums.LifecycleEvent;
import org.hibernate.annotations.Immutable;

@Entity
@Table(name = "charger_lifecycle_event")
@Doc(name = "charger_lifecycle_event", description = "Append-only registration, installation, movement, replacement and decommission history.")
@Getter
@Setter
@Immutable
public class ChargerLifecycleEvent extends UuidEntity {
    @Doc(nullable = false, description = "Same-schema reference to Charger for charger.")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "charger_id", nullable = false)
    private Charger charger;

    @Doc(nullable = false, enumClass = LifecycleEvent.class, description = "Event type.")
    @Enumerated(EnumType.STRING)
    @Column(name = "event_type", nullable = false, length = 14)
    private LifecycleEvent eventType;

    @Doc(nullable = true, description = "Same-schema reference to Hub for from hub.")
    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "from_hub_id", nullable = true)
    private Hub fromHub;

    @Doc(nullable = true, description = "Same-schema reference to Hub for to hub.")
    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "to_hub_id", nullable = true)
    private Hub toHub;

    @Doc(nullable = true, description = "Same-schema reference to Charger for replacement charger.")
    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "replacement_charger_id", nullable = true)
    private Charger replacementCharger;

    @Doc(nullable = true, lengthMax = 300, description = "Reason.")
    @Column(name = "reason", nullable = true, length = 300)
    private String reason;

    @Doc(nullable = true, description = "Logical actor reference for performed by; no cross-service database foreign key.")
    @Column(name = "performed_by", nullable = true)
    private UUID performedBy;

    @Doc(nullable = false, description = "Occurred at timestamp in UTC.")
    @Column(name = "occurred_at", nullable = false, columnDefinition = "timestamptz")
    private Instant occurredAt;
}
