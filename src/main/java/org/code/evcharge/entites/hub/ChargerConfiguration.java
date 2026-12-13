package org.code.evcharge.entites.hub;

import code.document.annotation.Doc;
import jakarta.persistence.*;
import java.time.Instant;
import lombok.Getter;
import lombok.Setter;

import org.code.evcharge.entites.AuditedEntity;
import org.code.evcharge.enums.ConfigSource;

@Entity
@Table(name = "charger_configuration", uniqueConstraints = @UniqueConstraint(name = "uk_charger_configuration_scope", columnNames = {"charger_id", "config_key"}))
@Doc(name = "charger_configuration", description = "A charger configuration key and value with its source and synchronization time.")
@Getter
@Setter
public class ChargerConfiguration extends AuditedEntity {
    @Doc(nullable = false, description = "Same-schema reference to Charger for charger.")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "charger_id", nullable = false)
    private Charger charger;

    @Doc(nullable = false, lengthMax = 100, description = "Config key.")
    @Column(name = "config_key", nullable = false, length = 100)
    private String configKey;

    @Doc(nullable = true, lengthMax = 1000, description = "Config value.")
    @Column(name = "config_value", nullable = true, length = 1000)
    private String configValue;

    @Doc(nullable = false, description = "Is readonly.")
    @Column(name = "is_readonly", nullable = false)
    private Boolean isReadonly;

    @Doc(nullable = false, enumClass = ConfigSource.class, description = "Source.")
    @Enumerated(EnumType.STRING)
    @Column(name = "source", nullable = false, length = 8)
    private ConfigSource source;

    @Doc(nullable = true, description = "Synced at timestamp in UTC.")
    @Column(name = "synced_at", nullable = true, columnDefinition = "timestamptz")
    private Instant syncedAt;
}
