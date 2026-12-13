package org.code.evcharge.entites.hub;

import code.document.annotation.Doc;
import jakarta.persistence.Access;
import jakarta.persistence.AccessType;
import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import org.code.evcharge.enums.ReadingContext;
import org.hibernate.annotations.Immutable;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Access(AccessType.FIELD)
@Table(name = "session_meter_value")
@Doc(name = "session_meter_value", description = "Append-only meter sample with a time-series composite key.")
@Immutable
@Getter
@Setter
public class SessionMeterValue {
    @Doc(nullable = false, description = "Session, timestamp, measurand and phase identifying the sample.")
    @EmbeddedId
    private SessionMeterValueId id;

    @Doc(nullable = false, description = "Same-schema charging session for the meter sample.")
    @MapsId("sessionId")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "session_id", nullable = false)
    private ChargingSession session;

    @Doc(nullable = false, description = "Connector identifier from the sample; no FK specified in the dictionary.")
    @Column(name = "connector_id", nullable = false)
    private UUID connectorId;

    @Doc(nullable = false, description = "Meter reading in the specified unit.")
    @Column(name = "value", nullable = false, precision = 14, scale = 4)
    private BigDecimal value;

    @Doc(nullable = false, lengthMax = 10, description = "Reading unit: Wh, kWh, W, A, V, %, or Celsius.")
    @Column(name = "unit", nullable = false, length = 10)
    private String unit;

    @Doc(nullable = false, enumClass = ReadingContext.class, description = "Reason or sampling event for the reading.")
    @Enumerated(EnumType.STRING)
    @Column(name = "context", nullable = false, length = 17)
    private ReadingContext context;

    @Doc(lengthMax = 10, description = "Measurement location: Outlet, EV or Inlet.")
    @Column(name = "location", length = 10)
    private String location;
}
