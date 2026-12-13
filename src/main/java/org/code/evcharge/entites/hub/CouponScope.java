package org.code.evcharge.entites.hub;

import code.document.annotation.Doc;
import jakarta.persistence.*;
import java.util.UUID;
import lombok.Getter;
import lombok.Setter;

import org.code.evcharge.entites.CreatedEntity;
import org.code.evcharge.enums.CouponScopeType;

@Entity
@Table(name = "coupon_scope")
@Doc(name = "coupon_scope", description = "Where a promotional coupon applies: all hubs, a hub, charger or connector type.")
@Getter
@Setter
public class CouponScope extends CreatedEntity {
    @Doc(nullable = false, description = "Same-schema reference to Coupon for coupon.")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "coupon_id", nullable = false)
    private Coupon coupon;

    @Doc(nullable = false, enumClass = CouponScopeType.class, description = "Scope type.")
    @Enumerated(EnumType.STRING)
    @Column(name = "scope_type", nullable = false, length = 14)
    private CouponScopeType scopeType;

    @Doc(nullable = true, description = "Same-schema reference to Hub for hub.")
    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "hub_id", nullable = true)
    private Hub hub;

    @Doc(nullable = true, description = "Same-schema reference to Charger for charger.")
    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "charger_id", nullable = true)
    private Charger charger;

    @Doc(nullable = true, description = "Logical reference to ev_sys.connector_type; no database foreign key.")
    @Column(name = "connector_type_id", nullable = true)
    private UUID connectorTypeId;
}
