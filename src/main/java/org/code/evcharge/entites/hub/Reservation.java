package org.code.evcharge.entites.hub;

import code.document.annotation.Doc;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;
import lombok.Getter;
import lombok.Setter;

import org.code.evcharge.entites.AuditedEntity;
import org.code.evcharge.enums.ReservationStatus;

@Entity
@Table(name = "reservation")
@Doc(name = "reservation", description = "Advance connector booking with an OCPP reservation identity and expiry.")
@Getter
@Setter
public class Reservation extends AuditedEntity {
    @Doc(nullable = false, unique = true, lengthMax = 20, description = "Reservation no.")
    @Column(name = "reservation_no", nullable = false, unique = true, length = 20)
    private String reservationNo;

    @Doc(nullable = false, description = "Logical reference to auth_core.user_account; no database foreign key.")
    @Column(name = "user_id", nullable = false)
    private UUID userId;

    @Doc(nullable = false, description = "Same-schema reference to Connector for connector.")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "connector_id", nullable = false)
    private Connector connector;

    @Doc(nullable = true, description = "Logical reference to auth_core.user_vehicle; no database foreign key.")
    @Column(name = "user_vehicle_id", nullable = true)
    private UUID userVehicleId;

    @Doc(nullable = true, hidden = true, lengthMax = 36, description = "Authorization token; never expose or log.")
    @Column(name = "id_token", nullable = true, length = 36)
    private String idToken;

    @Doc(nullable = true, description = "Ocpp reservation id.")
    @Column(name = "ocpp_reservation_id", nullable = true)
    private Integer ocppReservationId;

    @Doc(nullable = false, description = "Start at timestamp in UTC.")
    @Column(name = "start_at", nullable = false, columnDefinition = "timestamptz")
    private Instant startAt;

    @Doc(nullable = false, description = "Expires at timestamp in UTC.")
    @Column(name = "expires_at", nullable = false, columnDefinition = "timestamptz")
    private Instant expiresAt;

    @Doc(nullable = false, enumClass = ReservationStatus.class, description = "Status.")
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 9)
    private ReservationStatus status;

    @Doc(nullable = true, description = "Fee amount.")
    @Column(name = "fee_amount", nullable = true, precision = 10, scale = 2)
    private BigDecimal feeAmount;
}
