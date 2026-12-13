package org.code.evcharge.entites.hub;

import code.document.annotation.Doc;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.net.InetAddress;
import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;
import lombok.Getter;
import lombok.Setter;

import org.code.evcharge.entites.AuditedEntity;
import org.code.evcharge.enums.Availability;
import org.code.evcharge.enums.ChargerLifecycle;
import org.code.evcharge.enums.ChargerStatus;
import org.code.evcharge.enums.OcppVersion;
import org.code.evcharge.enums.SupplyType;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "charger", check = @CheckConstraint(name = "ck_charger_security_profile",
        constraint = "ocpp_security_profile between 0 and 3"))
@Doc(name = "charger", description = "A physical OCPP charging unit installed at a hub with per-machine capabilities and lifecycle state.")
@Getter
@Setter
public class Charger extends AuditedEntity {
    @Doc(nullable = false, unique = true, lengthMax = 50, description = "Charge id.")
    @Column(name = "charge_id", nullable = false, unique = true, length = 50)
    private String chargeId;

    @Doc(nullable = false, unique = true, lengthMax = 60, description = "Serial number.")
    @Column(name = "serial_number", nullable = false, unique = true, length = 60)
    private String serialNumber;

    @Doc(nullable = false, description = "Same-schema reference to Hub for hub.")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "hub_id", nullable = false)
    private Hub hub;

    @Doc(nullable = false, description = "Logical reference to ev_sys.charger_model; no database foreign key.")
    @Column(name = "charger_model_id", nullable = false)
    private UUID chargerModelId;

    @Doc(nullable = true, description = "Logical reference to ev_sys.manufactured_unit; no database foreign key.")
    @Column(name = "manufactured_unit_id", nullable = true)
    private UUID manufacturedUnitId;

    @Doc(nullable = true, lengthMax = 80, description = "Display name.")
    @Column(name = "display_name", nullable = true, length = 80)
    private String displayName;

    @Doc(nullable = false, enumClass = SupplyType.class, description = "Supply type.")
    @Enumerated(EnumType.STRING)
    @Column(name = "supply_type", nullable = false, length = 5)
    private SupplyType supplyType;

    @Doc(nullable = false, description = "Max output power kw.")
    @Column(name = "max_output_power_kw", nullable = false, precision = 8, scale = 2)
    private BigDecimal maxOutputPowerKw;

    @Doc(nullable = false, enumClass = OcppVersion.class, description = "Ocpp version.")
    @Enumerated(EnumType.STRING)
    @Column(name = "ocpp_version", nullable = false, length = 7)
    private OcppVersion ocppVersion;

    @Doc(nullable = true, lengthMax = 40, description = "Firmware version.")
    @Column(name = "firmware_version", nullable = true, length = 40)
    private String firmwareVersion;

    @Doc(nullable = false, description = "Connector count.")
    @Column(name = "connector_count", nullable = false)
    private Short connectorCount;

    @Doc(nullable = false, description = "Evse count.")
    @Column(name = "evse_count", nullable = false)
    private Short evseCount;

    @Doc(nullable = false, enumClass = ChargerStatus.class, description = "Ocpp status.")
    @Enumerated(EnumType.STRING)
    @Column(name = "ocpp_status", nullable = false, length = 11)
    private ChargerStatus ocppStatus;

    @Doc(nullable = false, enumClass = Availability.class, description = "Availability.")
    @Enumerated(EnumType.STRING)
    @Column(name = "availability", nullable = false, length = 11)
    private Availability availability;

    @Doc(nullable = false, enumClass = ChargerLifecycle.class, description = "Lifecycle state.")
    @Enumerated(EnumType.STRING)
    @Column(name = "lifecycle_state", nullable = false, length = 14)
    private ChargerLifecycle lifecycleState;

    @Doc(nullable = true, lengthMax = 500, description = "Qr code url.")
    @Column(name = "qr_code_url", nullable = true, length = 500)
    private String qrCodeUrl;

    @Doc(nullable = true, lengthMax = 500, description = "Primary image url.")
    @Column(name = "primary_image_url", nullable = true, length = 500)
    private String primaryImageUrl;

    @Doc(nullable = false, description = "OCPP connection security profile in the range 0 through 3.")
    @Column(name = "ocpp_security_profile", nullable = false)
    private Short ocppSecurityProfile;

    @Doc(nullable = true, hidden = true, lengthMax = 255, description = "Basic-auth password hash for OCPP connection; never expose or log.")
    @Column(name = "ocpp_password_hash", nullable = true, length = 255)
    private String ocppPasswordHash;

    @Doc(nullable = true, lengthMax = 100, description = "Client cert serial.")
    @Column(name = "client_cert_serial", nullable = true, length = 100)
    private String clientCertSerial;

    @Doc(nullable = true, lengthMax = 60, description = "Vendor name.")
    @Column(name = "vendor_name", nullable = true, length = 60)
    private String vendorName;

    @Doc(nullable = true, lengthMax = 60, description = "Meter serial.")
    @Column(name = "meter_serial", nullable = true, length = 60)
    private String meterSerial;

    @Doc(nullable = true, description = "Last known device IP address stored as PostgreSQL inet.")
    @JdbcTypeCode(SqlTypes.INET)
    @Column(name = "ip_address", nullable = true, columnDefinition = "inet")
    private InetAddress ipAddress;

    @Doc(nullable = true, description = "Heartbeat interval sec.")
    @Column(name = "heartbeat_interval_sec", nullable = true)
    private Integer heartbeatIntervalSec;

    @Doc(nullable = true, description = "Last boot at timestamp in UTC.")
    @Column(name = "last_boot_at", nullable = true, columnDefinition = "timestamptz")
    private Instant lastBootAt;

    @Doc(nullable = true, description = "Last heartbeat at timestamp in UTC.")
    @Column(name = "last_heartbeat_at", nullable = true, columnDefinition = "timestamptz")
    private Instant lastHeartbeatAt;

    @Doc(nullable = true, description = "Installed at timestamp in UTC.")
    @Column(name = "installed_at", nullable = true, columnDefinition = "timestamptz")
    private Instant installedAt;

    @Doc(nullable = true, description = "Commissioned at timestamp in UTC.")
    @Column(name = "commissioned_at", nullable = true, columnDefinition = "timestamptz")
    private Instant commissionedAt;

    @Doc(nullable = true, description = "Warranty end date.")
    @Column(name = "warranty_end", nullable = true)
    private LocalDate warrantyEnd;

    @Doc(nullable = true, description = "Same-schema reference to Charger for replaced by charger.")
    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "replaced_by_charger_id", nullable = true)
    private Charger replacedByCharger;

    @Doc(nullable = true, description = "Decommissioned at timestamp in UTC.")
    @Column(name = "decommissioned_at", nullable = true, columnDefinition = "timestamptz")
    private Instant decommissionedAt;

    @Doc(nullable = true, lengthMax = 200, description = "Decommission reason.")
    @Column(name = "decommission_reason", nullable = true, length = 200)
    private String decommissionReason;

    @Doc(nullable = false, description = "Is public.")
    @Column(name = "is_public", nullable = false)
    private Boolean isPublic;
}
