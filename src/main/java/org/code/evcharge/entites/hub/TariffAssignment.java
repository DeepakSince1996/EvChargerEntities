package org.code.evcharge.entites.hub;

import code.document.annotation.Doc;
import jakarta.persistence.*;
import java.time.Instant;
import lombok.Getter;
import lombok.Setter;

import org.code.evcharge.entites.AuditedEntity;
import org.code.evcharge.enums.CustomerSegment;
import org.code.evcharge.enums.RecordStatus;
import org.code.evcharge.enums.TariffScope;

@Entity
@Table(name = "tariff_assignment")
@Doc(name = "tariff_assignment", description = "Assignment of a tariff to a hardware scope and customer segment with priority and validity.")
@Getter
@Setter
public class TariffAssignment extends AuditedEntity {
    @Doc(nullable = false, description = "Same-schema reference to Tariff for tariff.")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "tariff_id", nullable = false)
    private Tariff tariff;

    @Doc(nullable = false, enumClass = TariffScope.class, description = "Scope type.")
    @Enumerated(EnumType.STRING)
    @Column(name = "scope_type", nullable = false, length = 12)
    private TariffScope scopeType;

    @Doc(nullable = true, description = "Same-schema reference to HubGroup for hub group.")
    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "hub_group_id", nullable = true)
    private HubGroup hubGroup;

    @Doc(nullable = true, description = "Same-schema reference to Hub for hub.")
    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "hub_id", nullable = true)
    private Hub hub;

    @Doc(nullable = true, description = "Same-schema reference to Charger for charger.")
    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "charger_id", nullable = true)
    private Charger charger;

    @Doc(nullable = true, description = "Same-schema reference to Connector for connector.")
    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "connector_id", nullable = true)
    private Connector connector;

    @Doc(nullable = false, enumClass = CustomerSegment.class, description = "Customer segment.")
    @Enumerated(EnumType.STRING)
    @Column(name = "customer_segment", nullable = false, length = 6)
    private CustomerSegment customerSegment;

    @Doc(nullable = false, description = "Higher priority wins when assignment scopes have equal specificity.")
    @Column(name = "priority", nullable = false)
    private Short priority;

    @Doc(nullable = false, description = "Effective from timestamp in UTC.")
    @Column(name = "effective_from", nullable = false, columnDefinition = "timestamptz")
    private Instant effectiveFrom;

    @Doc(nullable = true, description = "Effective to timestamp in UTC.")
    @Column(name = "effective_to", nullable = true, columnDefinition = "timestamptz")
    private Instant effectiveTo;

    @Doc(nullable = false, enumClass = RecordStatus.class, description = "Status.")
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 8)
    private RecordStatus status;
}
