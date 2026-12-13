package org.code.evcharge.entites.hub;

import code.document.annotation.Doc;
import com.fasterxml.jackson.databind.JsonNode;
import jakarta.persistence.*;
import java.time.Instant;
import lombok.Getter;
import lombok.Setter;

import org.code.evcharge.entites.UuidEntity;
import org.code.evcharge.enums.OutboxStatus;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "outbox_event")
@Doc(name = "outbox_event", description = "An event recorded in the business transaction for subsequent reliable publication to Kafka.")
@Getter
@Setter
public class OutboxEvent extends UuidEntity {
    @Doc(nullable = false, lengthMax = 60, description = "Aggregate type.")
    @Column(name = "aggregate_type", nullable = false, length = 60)
    private String aggregateType;

    @Doc(nullable = false, lengthMax = 64, description = "Aggregate id.")
    @Column(name = "aggregate_id", nullable = false, length = 64)
    private String aggregateId;

    @Doc(nullable = false, lengthMax = 80, description = "Event type.")
    @Column(name = "event_type", nullable = false, length = 80)
    private String eventType;

    @Doc(nullable = false, lengthMax = 100, description = "Kafka topic.")
    @Column(name = "kafka_topic", nullable = false, length = 100)
    private String kafkaTopic;

    @Doc(nullable = false, description = "Payload.")
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "payload", nullable = false, columnDefinition = "jsonb")
    private JsonNode payload;

    @Doc(nullable = false, enumClass = OutboxStatus.class, description = "Status.")
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 9)
    private OutboxStatus status;

    @Doc(nullable = false, description = "Number of attempted outbox publications.")
    @Column(name = "retry_count", nullable = false)
    private Short retryCount;

    @Doc(nullable = false, description = "Created at timestamp in UTC.")
    @Column(name = "created_at", nullable = false, columnDefinition = "timestamptz")
    private Instant createdAt;

    @Doc(nullable = true, description = "Published at timestamp in UTC.")
    @Column(name = "published_at", nullable = true, columnDefinition = "timestamptz")
    private Instant publishedAt;
}
