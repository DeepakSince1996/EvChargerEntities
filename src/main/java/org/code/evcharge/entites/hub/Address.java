package org.code.evcharge.entites.hub;

import code.document.annotation.Doc;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.UUID;
import lombok.Getter;
import lombok.Setter;

import org.code.evcharge.entites.AuditedEntity;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import org.locationtech.jts.geom.Point;

@Entity
@Table(name = "address")
@Doc(name = "address", description = "A postal and geographic address for a charging location or host.")
@Getter
@Setter
public class Address extends AuditedEntity {
    @Doc(nullable = false, lengthMax = 200, description = "First line of the street address.")
    @Column(name = "address_line1", nullable = false, length = 200)
    private String addressLine1;
    @Doc(nullable = true, lengthMax = 200, description = "Second line of the street address.")
    @Column(name = "address_line2", nullable = true, length = 200)
    private String addressLine2;
    @Doc(nullable = true, lengthMax = 150, description = "Nearby landmark used to locate the address.")
    @Column(name = "landmark", nullable = true, length = 150)
    private String landmark;
    @Doc(nullable = true, lengthMax = 100, description = "Locality containing the address.")
    @Column(name = "locality", nullable = true, length = 100)
    private String locality;
    @Doc(nullable = false, lengthMax = 100, description = "City containing the address.")
    @Column(name = "city", nullable = false, length = 100)
    private String city;
    @Doc(nullable = true, lengthMax = 100, description = "District containing the address.")
    @Column(name = "district", nullable = true, length = 100)
    private String district;
    @Doc(nullable = true, description = "Logical identifier of the external state record.")
    @Column(name = "state_id", nullable = true)
    private UUID stateId;
    @Doc(nullable = false, lengthMax = 12, description = "Postal code for the address.")
    @Column(name = "postal_code", nullable = false, length = 12)
    private String postalCode;
    @Doc(nullable = false, lengthMax = 2, description = "Two-letter country code.")
    @Column(name = "country_code", nullable = false, length = 2, columnDefinition = "char(2)")
    private String countryCode;
    @Doc(nullable = false, description = "Latitude of the address in degrees.")
    @Column(name = "latitude", nullable = false, precision = 9, scale = 6)
    private BigDecimal latitude;
    @Doc(nullable = false, description = "Longitude of the address in degrees.")
    @Column(name = "longitude", nullable = false, precision = 9, scale = 6)
    private BigDecimal longitude;
    @Doc(nullable = true, description = "WGS 84 point representing the geographic location.")
    @JdbcTypeCode(SqlTypes.GEOGRAPHY)
    @Column(name = "geo_point", nullable = true, columnDefinition = "geography(Point,4326)")
    private Point geoPoint;
    @Doc(nullable = true, lengthMax = 12, description = "Geohash of the address location.")
    @Column(name = "geohash", nullable = true, length = 12)
    private String geohash;
    @Doc(nullable = true, lengthMax = 255, description = "Google Places identifier for the location.")
    @Column(name = "google_place_id", nullable = true, length = 255)
    private String googlePlaceId;
    @Doc(nullable = true, lengthMax = 500, description = "Formatted address suitable for display.")
    @Column(name = "formatted_address", nullable = true, length = 500)
    private String formattedAddress;
}
