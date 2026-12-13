package org.code.evcharge.entites.hub;

import code.document.annotation.Doc;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;
import lombok.Getter;
import lombok.Setter;

@Embeddable
@Doc(name = "hub_facility_id", description = "Identifies a facility assigned to a specific charging hub.")
@Getter
@Setter
public class HubFacilityId implements Serializable {
    @Doc(nullable = false, description = "Identifier of the hub offering the facility.")
    @Column(name = "hub_id", nullable = false)
    private UUID hubId;

    @Doc(nullable = false, description = "Logical identifier of the external facility.")
    @Column(name = "facility_id", nullable = false)
    private UUID facilityId;

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof HubFacilityId)) return false;
        HubFacilityId that = (HubFacilityId) other;
        return Objects.equals(hubId, that.hubId) && Objects.equals(facilityId, that.facilityId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(hubId, facilityId);
    }
}
