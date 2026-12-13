package org.code.evcharge.entites.hub;

import code.document.annotation.Doc;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;
import lombok.Getter;
import lombok.Setter;

import org.code.evcharge.entites.UuidEntity;
import org.code.evcharge.enums.RedemptionStatus;

@Entity
@Table(name = "coupon_redemption", uniqueConstraints = @UniqueConstraint(name = "uk_coupon_redemption_scope", columnNames = {"coupon_id", "session_id"}))
@Doc(name = "coupon_redemption", description = "A coupon reserved, applied or reversed for one user charging session.")
@Getter
@Setter
public class CouponRedemption extends UuidEntity {
    @Doc(nullable = false, description = "Same-schema reference to Coupon for coupon.")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "coupon_id", nullable = false)
    private Coupon coupon;

    @Doc(nullable = false, description = "Logical reference to auth_core.user_account; no database foreign key.")
    @Column(name = "user_id", nullable = false)
    private UUID userId;

    @Doc(nullable = false, description = "Same-schema reference to ChargingSession for session.")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "session_id", nullable = false)
    private ChargingSession session;

    @Doc(nullable = false, description = "Discount amount.")
    @Column(name = "discount_amount", nullable = false, precision = 12, scale = 2)
    private BigDecimal discountAmount;

    @Doc(nullable = false, enumClass = RedemptionStatus.class, description = "Status.")
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 8)
    private RedemptionStatus status;

    @Doc(nullable = false, description = "Redeemed at timestamp in UTC.")
    @Column(name = "redeemed_at", nullable = false, columnDefinition = "timestamptz")
    private Instant redeemedAt;
}
