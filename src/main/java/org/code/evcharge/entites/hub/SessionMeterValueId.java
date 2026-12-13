package org.code.evcharge.entites.hub;

import code.document.annotation.Doc;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;
import java.util.UUID;
import lombok.Getter;
import lombok.Setter;
import org.code.evcharge.enums.Measurand;

@Embeddable
@Doc(name = "session_meter_value_id", description = "Identifies a meter reading within a charging session.")
@Getter
@Setter
public class SessionMeterValueId implements Serializable {
    @Doc(nullable = false, description = "Identifier of the session associated with the reading.")
    @Column(name = "session_id", nullable = false)
    private UUID sessionId;

    @Doc(nullable = false, description = "Time when the meter sample was taken.")
    @Column(name = "sampled_at", nullable = false, columnDefinition = "timestamptz")
    private Instant sampledAt;

    @Doc(nullable = false, enumClass = Measurand.class, description = "Quantity measured by the sample.")
    @Enumerated(EnumType.STRING)
    @Column(name = "measurand", nullable = false)
    private Measurand measurand;

    @Doc(nullable = false, lengthMax = 6, description = "Electrical phase to which the sample applies.")
    @Column(name = "phase", nullable = false, length = 6)
    private String phase;

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof SessionMeterValueId)) return false;
        SessionMeterValueId that = (SessionMeterValueId) other;
        return Objects.equals(sessionId, that.sessionId)
                && Objects.equals(sampledAt, that.sampledAt)
                && measurand == that.measurand
                && Objects.equals(phase, that.phase);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sessionId, sampledAt, measurand, phase);
    }
}
