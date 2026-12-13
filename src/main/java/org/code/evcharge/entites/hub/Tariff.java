package org.code.evcharge.entites.hub;

import code.document.annotation.Doc;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
import lombok.Getter;
import lombok.Setter;

import org.code.evcharge.entites.AuditedEntity;
import org.code.evcharge.enums.TariffStatus;
import org.code.evcharge.enums.TariffType;

@Entity
@Table(name = "tariff")
@Doc(name = "tariff", description = "A versioned price plan with currency, tax treatment, validity and status.")
@Getter
@Setter
public class Tariff extends AuditedEntity {
    @Doc(nullable = false, unique = true, lengthMax = 30, description = "Tariff code.")
    @Column(name = "tariff_code", nullable = false, unique = true, length = 30)
    private String tariffCode;

    @Doc(nullable = false, lengthMax = 100, description = "Name.")
    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Doc(nullable = true, lengthMax = 300, description = "Description.")
    @Column(name = "description", nullable = true, length = 300)
    private String description;

    @Doc(nullable = false, lengthMax = 3, description = "Currency code.")
    @Column(name = "currency_code", nullable = false, length = 3, columnDefinition = "char(3)")
    private String currencyCode;

    @Doc(nullable = false, enumClass = TariffType.class, description = "Tariff type.")
    @Enumerated(EnumType.STRING)
    @Column(name = "tariff_type", nullable = false, length = 6)
    private TariffType tariffType;

    @Doc(nullable = false, description = "Tax inclusive.")
    @Column(name = "tax_inclusive", nullable = false)
    private Boolean taxInclusive;

    @Doc(nullable = true, lengthMax = 20, description = "Tax code.")
    @Column(name = "tax_code", nullable = true, length = 20)
    private String taxCode;

    @Doc(nullable = true, description = "Min price.")
    @Column(name = "min_price", nullable = true, precision = 12, scale = 2)
    private BigDecimal minPrice;

    @Doc(nullable = true, description = "Max price.")
    @Column(name = "max_price", nullable = true, precision = 12, scale = 2)
    private BigDecimal maxPrice;

    @Doc(nullable = true, description = "Valid from timestamp in UTC.")
    @Column(name = "valid_from", nullable = true, columnDefinition = "timestamptz")
    private Instant validFrom;

    @Doc(nullable = true, description = "Valid to timestamp in UTC.")
    @Column(name = "valid_to", nullable = true, columnDefinition = "timestamptz")
    private Instant validTo;

    @Doc(nullable = false, enumClass = TariffStatus.class, description = "Status.")
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 8)
    private TariffStatus status;

    @Doc(nullable = false, description = "Version no.")
    @Column(name = "version_no", nullable = false)
    private Short versionNo;

    @Doc(nullable = true, description = "Same-schema reference to Tariff for parent tariff.")
    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "parent_tariff_id", nullable = true)
    private Tariff parentTariff;
}
