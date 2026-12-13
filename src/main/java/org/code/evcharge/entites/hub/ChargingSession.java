package org.code.evcharge.entites.hub;

import code.document.annotation.Doc;
import com.fasterxml.jackson.databind.JsonNode;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;
import lombok.Getter;
import lombok.Setter;

import org.code.evcharge.entites.AuditedEntity;
import org.code.evcharge.enums.PaymentStatus;
import org.code.evcharge.enums.SessionAuthMethod;
import org.code.evcharge.enums.SessionStatus;
import org.code.evcharge.enums.StopReason;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "charging_session")
@Doc(name = "charging_session", description = "One charging event with frozen pricing, meter totals, charging lifecycle and billing references.")
@Getter
@Setter
public class ChargingSession extends AuditedEntity {
    @Doc(nullable = false, unique = true, lengthMax = 24, description = "Session no.")
    @Column(name = "session_no", nullable = false, unique = true, length = 24)
    private String sessionNo;

    @Doc(nullable = true, lengthMax = 36, description = "Ocpp transaction id.")
    @Column(name = "ocpp_transaction_id", nullable = true, length = 36)
    private String ocppTransactionId;

    @Doc(nullable = false, description = "Same-schema reference to Hub for hub.")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "hub_id", nullable = false)
    private Hub hub;

    @Doc(nullable = false, description = "Same-schema reference to Charger for charger.")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "charger_id", nullable = false)
    private Charger charger;

    @Doc(nullable = false, description = "Same-schema reference to Evse for evse.")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "evse_id", nullable = false)
    private Evse evse;

    @Doc(nullable = false, description = "Same-schema reference to Connector for connector.")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "connector_id", nullable = false)
    private Connector connector;

    @Doc(nullable = true, description = "Logical reference to auth_core.user_account; no database foreign key.")
    @Column(name = "user_id", nullable = true)
    private UUID userId;

    @Doc(nullable = true, description = "Logical reference to auth_core.user_vehicle; no database foreign key.")
    @Column(name = "user_vehicle_id", nullable = true)
    private UUID userVehicleId;

    @Doc(nullable = true, hidden = true, lengthMax = 36, description = "Authorization token; never expose or log.")
    @Column(name = "id_token", nullable = true, length = 36)
    private String idToken;

    @Doc(nullable = false, enumClass = SessionAuthMethod.class, description = "Auth method.")
    @Enumerated(EnumType.STRING)
    @Column(name = "auth_method", nullable = false, length = 15)
    private SessionAuthMethod authMethod;

    @Doc(nullable = true, description = "Same-schema reference to Reservation for reservation.")
    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "reservation_id", nullable = true)
    private Reservation reservation;

    @Doc(nullable = false, description = "Same-schema reference to Tariff for tariff.")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "tariff_id", nullable = false)
    private Tariff tariff;

    @Doc(nullable = false, description = "Frozen tariff, components and restrictions at session start; later tariff changes must not alter it.")
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "tariff_snapshot", nullable = false, columnDefinition = "jsonb")
    private JsonNode tariffSnapshot;

    @Doc(nullable = true, description = "Same-schema reference to Coupon for coupon.")
    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "coupon_id", nullable = true)
    private Coupon coupon;

    @Doc(nullable = false, enumClass = SessionStatus.class, description = "Status.")
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 10)
    private SessionStatus status;

    @Doc(nullable = false, description = "Requested at timestamp in UTC.")
    @Column(name = "requested_at", nullable = false, columnDefinition = "timestamptz")
    private Instant requestedAt;

    @Doc(nullable = true, description = "Started at timestamp in UTC.")
    @Column(name = "started_at", nullable = true, columnDefinition = "timestamptz")
    private Instant startedAt;

    @Doc(nullable = true, description = "Stopped at timestamp in UTC.")
    @Column(name = "stopped_at", nullable = true, columnDefinition = "timestamptz")
    private Instant stoppedAt;

    @Doc(nullable = true, description = "Plugged out at timestamp in UTC.")
    @Column(name = "plugged_out_at", nullable = true, columnDefinition = "timestamptz")
    private Instant pluggedOutAt;

    @Doc(nullable = true, description = "Idle minutes.")
    @Column(name = "idle_minutes", nullable = true)
    private Integer idleMinutes;

    @Doc(nullable = true, description = "Cumulative energy meter register at start, in Wh.")
    @Column(name = "meter_start_wh", nullable = true)
    private Long meterStartWh;

    @Doc(nullable = true, description = "Cumulative energy meter register at stop, in Wh.")
    @Column(name = "meter_stop_wh", nullable = true)
    private Long meterStopWh;

    @Doc(nullable = true, description = "Energy delivered in kWh.")
    @Column(name = "energy_kwh", nullable = true, precision = 12, scale = 4)
    private BigDecimal energyKwh;

    @Doc(nullable = true, description = "Duration sec.")
    @Column(name = "duration_sec", nullable = true)
    private Integer durationSec;

    @Doc(nullable = true, description = "Start soc pct.")
    @Column(name = "start_soc_pct", nullable = true)
    private Short startSocPct;

    @Doc(nullable = true, description = "End soc pct.")
    @Column(name = "end_soc_pct", nullable = true)
    private Short endSocPct;

    @Doc(nullable = true, description = "Target soc pct.")
    @Column(name = "target_soc_pct", nullable = true)
    private Short targetSocPct;

    @Doc(nullable = true, description = "Energy limit kwh.")
    @Column(name = "energy_limit_kwh", nullable = true, precision = 10, scale = 3)
    private BigDecimal energyLimitKwh;

    @Doc(nullable = true, description = "Amount limit.")
    @Column(name = "amount_limit", nullable = true, precision = 12, scale = 2)
    private BigDecimal amountLimit;

    @Doc(nullable = true, description = "Max power kw.")
    @Column(name = "max_power_kw", nullable = true, precision = 8, scale = 2)
    private BigDecimal maxPowerKw;

    @Doc(nullable = true, enumClass = StopReason.class, description = "Stop reason.")
    @Enumerated(EnumType.STRING)
    @Column(name = "stop_reason", nullable = true, length = 15)
    private StopReason stopReason;

    @Doc(nullable = true, description = "Logical actor reference for stopped by; no cross-service database foreign key.")
    @Column(name = "stopped_by", nullable = true)
    private UUID stoppedBy;

    @Doc(nullable = true, description = "Estimated amount.")
    @Column(name = "estimated_amount", nullable = true, precision = 12, scale = 2)
    private BigDecimal estimatedAmount;

    @Doc(nullable = true, description = "Energy amount.")
    @Column(name = "energy_amount", nullable = true, precision = 12, scale = 2)
    private BigDecimal energyAmount;

    @Doc(nullable = true, description = "Time amount.")
    @Column(name = "time_amount", nullable = true, precision = 12, scale = 2)
    private BigDecimal timeAmount;

    @Doc(nullable = true, description = "Idle fee.")
    @Column(name = "idle_fee", nullable = true, precision = 12, scale = 2)
    private BigDecimal idleFee;

    @Doc(nullable = true, description = "Flat fee.")
    @Column(name = "flat_fee", nullable = true, precision = 12, scale = 2)
    private BigDecimal flatFee;

    @Doc(nullable = true, description = "Discount amount.")
    @Column(name = "discount_amount", nullable = true, precision = 12, scale = 2)
    private BigDecimal discountAmount;

    @Doc(nullable = true, description = "Tax amount.")
    @Column(name = "tax_amount", nullable = true, precision = 12, scale = 2)
    private BigDecimal taxAmount;

    @Doc(nullable = true, description = "Total amount.")
    @Column(name = "total_amount", nullable = true, precision = 12, scale = 2)
    private BigDecimal totalAmount;

    @Doc(nullable = false, lengthMax = 3, description = "Currency code.")
    @Column(name = "currency_code", nullable = false, length = 3, columnDefinition = "char(3)")
    private String currencyCode;

    @Doc(nullable = true, lengthMax = 64, description = "Logical reference to a payment-service wallet hold or pre-authorization.")
    @Column(name = "payment_hold_ref", nullable = true, length = 64)
    private String paymentHoldRef;

    @Doc(nullable = false, enumClass = PaymentStatus.class, description = "Payment status.")
    @Enumerated(EnumType.STRING)
    @Column(name = "payment_status", nullable = false, length = 8)
    private PaymentStatus paymentStatus;

    @Doc(nullable = true, lengthMax = 64, description = "Logical reference to a payment-service invoice.")
    @Column(name = "invoice_ref", nullable = true, length = 64)
    private String invoiceRef;

    @Doc(nullable = true, description = "Billing synced at timestamp in UTC.")
    @Column(name = "billing_synced_at", nullable = true, columnDefinition = "timestamptz")
    private Instant billingSyncedAt;
}
