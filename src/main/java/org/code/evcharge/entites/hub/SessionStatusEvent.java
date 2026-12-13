package org.code.evcharge.entites.hub;

import code.document.annotation.Doc;
import com.fasterxml.jackson.databind.JsonNode;
import jakarta.persistence.*;
import java.time.Instant;
import lombok.Getter;
import lombok.Setter;

import org.code.evcharge.entites.UuidEntity;
import org.code.evcharge.enums.SessionStatus;
import org.code.evcharge.enums.StatusSource;
import org.hibernate.annotations.Immutable;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "session_status_event")
@Doc(name = "session_status_event", description = "Append-only charging session state transitions with their source and diagnostic details.")
@Getter
@Setter
@Immutable
public class SessionStatusEvent extends UuidEntity {
    @Doc(nullable = false, description = "Same-schema reference to ChargingSession for session.")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "session_id", nullable = false)
    private ChargingSession session;

    @Doc(nullable = true, enumClass = SessionStatus.class, description = "From status.")
    @Enumerated(EnumType.STRING)
    @Column(name = "from_status", nullable = true, length = 10)
    private SessionStatus fromStatus;

    @Doc(nullable = false, enumClass = SessionStatus.class, description = "To status.")
    @Enumerated(EnumType.STRING)
    @Column(name = "to_status", nullable = false, length = 10)
    private SessionStatus toStatus;

    @Doc(nullable = false, enumClass = StatusSource.class, description = "Source.")
    @Enumerated(EnumType.STRING)
    @Column(name = "source", nullable = false, length = 6)
    private StatusSource source;

    @Doc(nullable = true, description = "Details.")
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "details", nullable = true, columnDefinition = "jsonb")
    private JsonNode details;

    @Doc(nullable = false, description = "Occurred at timestamp in UTC.")
    @Column(name = "occurred_at", nullable = false, columnDefinition = "timestamptz")
    private Instant occurredAt;
}
