package org.code.evcharge.entites.hub;

import org.code.evcharge.entites.AuditedRecord;

import code.document.annotation.Doc;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapsId;
import jakarta.persistence.Column;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "hub_facility")
@Doc(name = "hub_facility", description = "A master facility available at a hub, with payment and display notes.")
@Getter
@Setter
public class HubFacility extends AuditedRecord {
    @Doc(nullable = false, description = "Composite hub and external facility identifiers.")
    @EmbeddedId
    private HubFacilityId id;

    @Doc(nullable = false, description = "Same-schema hub offering this facility.")
    @MapsId("hubId")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "hub_id", nullable = false)
    private Hub hub;

    @Doc(description = "Whether the facility is chargeable.")
    @Column(name = "is_paid")
    private Boolean isPaid;

    @Doc(lengthMax = 200, description = "Additional facility details, such as opening hours.")
    @Column(name = "remarks", length = 200)
    private String remarks;
}
