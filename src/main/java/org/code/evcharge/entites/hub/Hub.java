package org.code.evcharge.entites.hub;

import code.document.annotation.Doc;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
import lombok.Getter;
import lombok.Setter;

import org.code.evcharge.entites.AuditedEntity;
import org.code.evcharge.enums.HubAccessType;
import org.code.evcharge.enums.HubOwnerType;
import org.code.evcharge.enums.HubStatus;
import org.code.evcharge.enums.ParkingType;
import org.code.evcharge.enums.SiteType;

@Entity
@Table(name = "hub", check = @CheckConstraint(name = "ck_hub_owner",
        constraint = "(owner_type = 'HOST' and host_id is not null) or (owner_type = 'ORGANISATION' and host_id is null)"))
@Doc(name = "hub", description = "A physical charging site with ownership, access, operating conditions and map visibility.")
@Getter
@Setter
public class Hub extends AuditedEntity {
    @Doc(nullable = false, unique = true, lengthMax = 30, description = "Hub code.")
    @Column(name = "hub_code", nullable = false, unique = true, length = 30)
    private String hubCode;

    @Doc(nullable = false, lengthMax = 150, description = "Name.")
    @Column(name = "name", nullable = false, length = 150)
    private String name;

    @Doc(nullable = true, description = "Description.")
    @Column(name = "description", nullable = true, columnDefinition = "text")
    private String description;

    @Doc(nullable = false, description = "Same-schema reference to Address for address.")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "address_id", nullable = false)
    private Address address;

    @Doc(nullable = true, description = "Same-schema reference to HubGroup for hub group.")
    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "hub_group_id", nullable = true)
    private HubGroup hubGroup;

    @Doc(nullable = false, enumClass = HubOwnerType.class, description = "Owner type.")
    @Enumerated(EnumType.STRING)
    @Column(name = "owner_type", nullable = false, length = 12)
    private HubOwnerType ownerType;

    @Doc(nullable = true, description = "Same-schema reference to HubHost for host.")
    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "host_id", nullable = true)
    private HubHost host;

    @Doc(nullable = true, enumClass = ParkingType.class, description = "Parking type.")
    @Enumerated(EnumType.STRING)
    @Column(name = "parking_type_id", nullable = true, length = 16)
    private ParkingType parkingTypeId;

    @Doc(nullable = false, enumClass = HubAccessType.class, description = "Access type.")
    @Enumerated(EnumType.STRING)
    @Column(name = "access_type", nullable = false, length = 10)
    private HubAccessType accessType;

    @Doc(nullable = true, enumClass = SiteType.class, description = "Site type.")
    @Enumerated(EnumType.STRING)
    @Column(name = "site_type", nullable = true, length = 14)
    private SiteType siteType;

    @Doc(nullable = false, description = "Is open 24x7.")
    @Column(name = "is_open_24x7", nullable = false)
    private Boolean isOpen24x7;

    @Doc(nullable = false, lengthMax = 50, description = "IANA site timezone used for hours and tariff time windows.")
    @Column(name = "timezone", nullable = false, length = 50)
    private String timezone;

    @Doc(nullable = false, enumClass = HubStatus.class, description = "Status.")
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 14)
    private HubStatus status;

    @Doc(nullable = true, description = "Total parking slots.")
    @Column(name = "total_parking_slots", nullable = true)
    private Short totalParkingSlots;

    @Doc(nullable = true, description = "Ev parking slots.")
    @Column(name = "ev_parking_slots", nullable = true)
    private Short evParkingSlots;

    @Doc(nullable = true, description = "DISCOM-sanctioned electrical load limit for hub load management.")
    @Column(name = "sanctioned_load_kw", nullable = true, precision = 10, scale = 2)
    private BigDecimal sanctionedLoadKw;

    @Doc(nullable = true, lengthMax = 100, description = "Discom name.")
    @Column(name = "discom_name", nullable = true, length = 100)
    private String discomName;

    @Doc(nullable = true, lengthMax = 50, description = "Electricity connection no.")
    @Column(name = "electricity_connection_no", nullable = true, length = 50)
    private String electricityConnectionNo;

    @Doc(nullable = true, lengthMax = 20, description = "Contact phone.")
    @Column(name = "contact_phone", nullable = true, length = 20)
    private String contactPhone;

    @Doc(nullable = true, lengthMax = 150, description = "Contact email.")
    @Column(name = "contact_email", nullable = true, length = 150)
    private String contactEmail;

    @Doc(nullable = false, description = "Is visible on map.")
    @Column(name = "is_visible_on_map", nullable = false)
    private Boolean isVisibleOnMap;

    @Doc(nullable = true, description = "Charger count.")
    @Column(name = "charger_count", nullable = true)
    private Short chargerCount;

    @Doc(nullable = true, description = "Commissioned at timestamp in UTC.")
    @Column(name = "commissioned_at", nullable = true, columnDefinition = "timestamptz")
    private Instant commissionedAt;

    @Doc(nullable = true, description = "Rating avg.")
    @Column(name = "rating_avg", nullable = true, precision = 3, scale = 2)
    private BigDecimal ratingAvg;

    @Doc(nullable = true, description = "Rating count.")
    @Column(name = "rating_count", nullable = true)
    private Integer ratingCount;
}
