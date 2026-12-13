package org.code.evcharge.entites.hub;

import code.document.annotation.Doc;
import com.fasterxml.jackson.databind.JsonNode;
import jakarta.persistence.*;
import java.time.Instant;
import lombok.Getter;
import lombok.Setter;

import org.code.evcharge.entites.AuditedEntity;
import org.code.evcharge.enums.ProfileKind;
import org.code.evcharge.enums.ProfilePurpose;
import org.code.evcharge.enums.RateUnit;
import org.code.evcharge.enums.RecordStatus;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "charging_profile")
@Doc(name = "charging_profile", description = "An OCPP smart-charging power/current schedule for a charger, EVSE or session.")
@Getter
@Setter
public class ChargingProfile extends AuditedEntity {
    @Doc(nullable = false, description = "Same-schema reference to Charger for charger.")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "charger_id", nullable = false)
    private Charger charger;

    @Doc(nullable = true, description = "Same-schema reference to Evse for evse.")
    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "evse_id", nullable = true)
    private Evse evse;

    @Doc(nullable = false, description = "Ocpp profile id.")
    @Column(name = "ocpp_profile_id", nullable = false)
    private Integer ocppProfileId;

    @Doc(nullable = false, enumClass = ProfilePurpose.class, description = "Purpose.")
    @Enumerated(EnumType.STRING)
    @Column(name = "purpose", nullable = false, length = 16)
    private ProfilePurpose purpose;

    @Doc(nullable = false, description = "Stack level.")
    @Column(name = "stack_level", nullable = false)
    private Short stackLevel;

    @Doc(nullable = false, enumClass = ProfileKind.class, description = "Kind.")
    @Enumerated(EnumType.STRING)
    @Column(name = "kind", nullable = false, length = 9)
    private ProfileKind kind;

    @Doc(nullable = true, lengthMax = 10, description = "Recurrency.")
    @Column(name = "recurrency", nullable = true, length = 10)
    private String recurrency;

    @Doc(nullable = false, enumClass = RateUnit.class, description = "Rate unit.")
    @Enumerated(EnumType.STRING)
    @Column(name = "rate_unit", nullable = false, length = 1)
    private RateUnit rateUnit;

    @Doc(nullable = false, description = "JSON charging periods containing start offset, power/current limit and phases.")
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "schedule", nullable = false, columnDefinition = "jsonb")
    private JsonNode schedule;

    @Doc(nullable = true, description = "Valid from timestamp in UTC.")
    @Column(name = "valid_from", nullable = true, columnDefinition = "timestamptz")
    private Instant validFrom;

    @Doc(nullable = true, description = "Valid to timestamp in UTC.")
    @Column(name = "valid_to", nullable = true, columnDefinition = "timestamptz")
    private Instant validTo;

    @Doc(nullable = true, description = "Same-schema reference to ChargingSession for session.")
    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "session_id", nullable = true)
    private ChargingSession session;

    @Doc(nullable = false, enumClass = RecordStatus.class, description = "Status.")
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 8)
    private RecordStatus status;
}
