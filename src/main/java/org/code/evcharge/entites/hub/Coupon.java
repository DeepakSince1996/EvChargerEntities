package org.code.evcharge.entites.hub;

import code.document.annotation.Doc;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
import lombok.Getter;
import lombok.Setter;

import org.code.evcharge.entites.AuditedEntity;
import org.code.evcharge.enums.CustomerSegment;
import org.code.evcharge.enums.DiscountType;
import org.code.evcharge.enums.RecordStatus;

@Entity
@Table(name = "coupon")
@Doc(name = "coupon", description = "A promotional discount with eligibility, validity and redemption limits.")
@Getter
@Setter
public class Coupon extends AuditedEntity {
    @Doc(nullable = false, unique = true, lengthMax = 30, description = "Code.")
    @Column(name = "code", nullable = false, unique = true, length = 30)
    private String code;

    @Doc(nullable = false, lengthMax = 100, description = "Name.")
    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Doc(nullable = true, lengthMax = 300, description = "Description.")
    @Column(name = "description", nullable = true, length = 300)
    private String description;

    @Doc(nullable = false, enumClass = DiscountType.class, description = "Discount type.")
    @Enumerated(EnumType.STRING)
    @Column(name = "discount_type", nullable = false, length = 12)
    private DiscountType discountType;

    @Doc(nullable = false, description = "Percentage, amount, free kWh or free minutes according to discount type.")
    @Column(name = "discount_value", nullable = false, precision = 12, scale = 2)
    private BigDecimal discountValue;

    @Doc(nullable = true, description = "Max discount amount.")
    @Column(name = "max_discount_amount", nullable = true, precision = 12, scale = 2)
    private BigDecimal maxDiscountAmount;

    @Doc(nullable = true, description = "Min session amount.")
    @Column(name = "min_session_amount", nullable = true, precision = 12, scale = 2)
    private BigDecimal minSessionAmount;

    @Doc(nullable = true, description = "Total usage limit.")
    @Column(name = "total_usage_limit", nullable = true)
    private Integer totalUsageLimit;

    @Doc(nullable = true, description = "Per user limit.")
    @Column(name = "per_user_limit", nullable = true)
    private Short perUserLimit;

    @Doc(nullable = false, description = "Redemptions counted so far; update atomically within the service transaction.")
    @Column(name = "used_count", nullable = false)
    private Integer usedCount;

    @Doc(nullable = false, description = "First session only.")
    @Column(name = "first_session_only", nullable = false)
    private Boolean firstSessionOnly;

    @Doc(nullable = false, description = "Is stackable.")
    @Column(name = "is_stackable", nullable = false)
    private Boolean isStackable;

    @Doc(nullable = true, enumClass = CustomerSegment.class, description = "Customer segment.")
    @Enumerated(EnumType.STRING)
    @Column(name = "customer_segment", nullable = true, length = 6)
    private CustomerSegment customerSegment;

    @Doc(nullable = false, description = "Valid from timestamp in UTC.")
    @Column(name = "valid_from", nullable = false, columnDefinition = "timestamptz")
    private Instant validFrom;

    @Doc(nullable = false, description = "Valid to timestamp in UTC.")
    @Column(name = "valid_to", nullable = false, columnDefinition = "timestamptz")
    private Instant validTo;

    @Doc(nullable = false, enumClass = RecordStatus.class, description = "Status.")
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 8)
    private RecordStatus status;
}
