package org.code.evcharge.entites.hub;

import code.document.annotation.Doc;
import jakarta.persistence.*;
import java.time.Instant;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

import org.code.evcharge.entites.AuditedEntity;
import org.code.evcharge.enums.NetworkType;
import org.code.evcharge.enums.NetworkTypeConverter;
import org.code.evcharge.enums.SimStatus;

@Entity
@Table(name = "charger_sim")
@Doc(name = "charger_sim", description = "Cellular SIM details and installation history, including SIM swaps.")
@Getter
@Setter
public class ChargerSim extends AuditedEntity {
    @Doc(nullable = false, description = "Same-schema reference to Charger for charger.")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "charger_id", nullable = false)
    private Charger charger;

    @Doc(nullable = false, unique = true, lengthMax = 22, description = "Iccid.")
    @Column(name = "iccid", nullable = false, unique = true, length = 22)
    private String iccid;

    @Doc(nullable = true, lengthMax = 15, description = "Imsi.")
    @Column(name = "imsi", nullable = true, length = 15)
    private String imsi;

    @Doc(nullable = true, lengthMax = 15, description = "Msisdn.")
    @Column(name = "msisdn", nullable = true, length = 15)
    private String msisdn;

    @Doc(nullable = false, lengthMax = 60, description = "Sim operator.")
    @Column(name = "sim_operator", nullable = false, length = 60)
    private String simOperator;

    @Doc(nullable = true, lengthMax = 100, description = "Apn.")
    @Column(name = "apn", nullable = true, length = 100)
    private String apn;

    @Doc(nullable = true, enumClass = NetworkType.class, allowedValues = {"2G", "4G", "5G", "NB_IOT", "LTE_M"}, description = "Network type.")
    @Convert(converter = NetworkTypeConverter.class)
    @Column(name = "network_type", nullable = true, length = 6)
    private NetworkType networkType;

    @Doc(nullable = true, lengthMax = 60, description = "Plan name.")
    @Column(name = "plan_name", nullable = true, length = 60)
    private String planName;

    @Doc(nullable = true, description = "Data limit mb.")
    @Column(name = "data_limit_mb", nullable = true)
    private Integer dataLimitMb;

    @Doc(nullable = true, description = "Activation date date.")
    @Column(name = "activation_date", nullable = true)
    private LocalDate activationDate;

    @Doc(nullable = true, description = "Expiry date date.")
    @Column(name = "expiry_date", nullable = true)
    private LocalDate expiryDate;

    @Doc(nullable = false, enumClass = SimStatus.class, description = "Status.")
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 9)
    private SimStatus status;

    @Doc(nullable = false, description = "Whether this is the installed SIM; an external partial unique index permits only one per charger.")
    @Column(name = "is_current", nullable = false)
    private Boolean isCurrent;

    @Doc(nullable = true, description = "Installed at timestamp in UTC.")
    @Column(name = "installed_at", nullable = true, columnDefinition = "timestamptz")
    private Instant installedAt;

    @Doc(nullable = true, description = "Removed at timestamp in UTC.")
    @Column(name = "removed_at", nullable = true, columnDefinition = "timestamptz")
    private Instant removedAt;
}
