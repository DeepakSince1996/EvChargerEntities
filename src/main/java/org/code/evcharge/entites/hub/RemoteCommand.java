package org.code.evcharge.entites.hub;

import code.document.annotation.Doc;
import com.fasterxml.jackson.databind.JsonNode;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;
import lombok.Getter;
import lombok.Setter;

import org.code.evcharge.entites.UuidEntity;
import org.code.evcharge.enums.CommandStatus;
import org.code.evcharge.enums.CommandType;
import org.code.evcharge.enums.RequestSource;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "remote_command")
@Doc(name = "remote_command", description = "An asynchronous platform-to-charger OCPP command and its response or timeout.")
@Getter
@Setter
public class RemoteCommand extends UuidEntity {
    @Doc(nullable = false, description = "Same-schema reference to Charger for charger.")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "charger_id", nullable = false)
    private Charger charger;

    @Doc(nullable = true, description = "Same-schema reference to Evse for evse.")
    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "evse_id", nullable = true)
    private Evse evse;

    @Doc(nullable = true, description = "Same-schema reference to Connector for connector.")
    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "connector_id", nullable = true)
    private Connector connector;

    @Doc(nullable = false, enumClass = CommandType.class, description = "Command type.")
    @Enumerated(EnumType.STRING)
    @Column(name = "command_type", nullable = false, length = 22)
    private CommandType commandType;

    @Doc(nullable = true, description = "Payload.")
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "payload", nullable = true, columnDefinition = "jsonb")
    private JsonNode payload;

    @Doc(nullable = false, unique = true, lengthMax = 36, description = "Unique OCPP message identifier used to correlate the asynchronous response.")
    @Column(name = "ocpp_message_id", nullable = false, unique = true, length = 36)
    private String ocppMessageId;

    @Doc(nullable = true, description = "Same-schema reference to ChargingSession for session.")
    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "session_id", nullable = true)
    private ChargingSession session;

    @Doc(nullable = true, description = "Same-schema reference to BulkJobItem for bulk job item.")
    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "bulk_job_item_id", nullable = true)
    private BulkJobItem bulkJobItem;

    @Doc(nullable = false, enumClass = CommandStatus.class, description = "Status.")
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 9)
    private CommandStatus status;

    @Doc(nullable = true, description = "Response payload.")
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "response_payload", nullable = true, columnDefinition = "jsonb")
    private JsonNode responsePayload;

    @Doc(nullable = true, description = "Logical actor reference for requested by; no cross-service database foreign key.")
    @Column(name = "requested_by", nullable = true)
    private UUID requestedBy;

    @Doc(nullable = false, enumClass = RequestSource.class, description = "Request source.")
    @Enumerated(EnumType.STRING)
    @Column(name = "request_source", nullable = false, length = 10)
    private RequestSource requestSource;

    @Doc(nullable = false, description = "Requested at timestamp in UTC.")
    @Column(name = "requested_at", nullable = false, columnDefinition = "timestamptz")
    private Instant requestedAt;

    @Doc(nullable = true, description = "Sent at timestamp in UTC.")
    @Column(name = "sent_at", nullable = true, columnDefinition = "timestamptz")
    private Instant sentAt;

    @Doc(nullable = true, description = "Responded at timestamp in UTC.")
    @Column(name = "responded_at", nullable = true, columnDefinition = "timestamptz")
    private Instant respondedAt;

    @Doc(nullable = true, description = "Deadline for a command response.")
    @Column(name = "timeout_at", nullable = true, columnDefinition = "timestamptz")
    private Instant timeoutAt;
}
