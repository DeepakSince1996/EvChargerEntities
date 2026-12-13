package org.code.evcharge.entites.hub;

import code.document.annotation.Doc;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;
import lombok.Getter;
import lombok.Setter;

import org.code.evcharge.entites.AuditedEntity;
import org.code.evcharge.enums.HostType;
import org.code.evcharge.enums.KycStatus;
import org.code.evcharge.enums.RecordStatus;
import org.code.evcharge.enums.RevenueShareModel;

@Entity
@Table(name = "hub_host")
@Doc(name = "hub_host", description = "A third-party site owner with contact, agreement and revenue-sharing information.")
@Getter
@Setter
public class HubHost extends AuditedEntity {
    @Doc(nullable = false, enumClass = HostType.class, description = "Host type.")
    @Enumerated(EnumType.STRING)
    @Column(name = "host_type", nullable = false, length = 10)
    private HostType hostType;

    @Doc(nullable = false, lengthMax = 150, description = "Host name.")
    @Column(name = "host_name", nullable = false, length = 150)
    private String hostName;

    @Doc(nullable = true, lengthMax = 200, description = "Business name.")
    @Column(name = "business_name", nullable = true, length = 200)
    private String businessName;

    @Doc(nullable = true, lengthMax = 150, description = "Contact person.")
    @Column(name = "contact_person", nullable = true, length = 150)
    private String contactPerson;

    @Doc(nullable = false, lengthMax = 20, description = "Contact phone.")
    @Column(name = "contact_phone", nullable = false, length = 20)
    private String contactPhone;

    @Doc(nullable = true, lengthMax = 150, description = "Contact email.")
    @Column(name = "contact_email", nullable = true, length = 150)
    private String contactEmail;

    @Doc(nullable = true, lengthMax = 20, description = "Alternate phone.")
    @Column(name = "alternate_phone", nullable = true, length = 20)
    private String alternatePhone;

    @Doc(nullable = true, description = "Same-schema reference to Address for address.")
    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "address_id", nullable = true)
    private Address address;

    @Doc(nullable = true, lengthMax = 60, description = "Agreement ref.")
    @Column(name = "agreement_ref", nullable = true, length = 60)
    private String agreementRef;

    @Doc(nullable = true, description = "Agreement start date.")
    @Column(name = "agreement_start", nullable = true)
    private LocalDate agreementStart;

    @Doc(nullable = true, description = "Agreement end date.")
    @Column(name = "agreement_end", nullable = true)
    private LocalDate agreementEnd;

    @Doc(nullable = false, enumClass = RevenueShareModel.class, description = "Revenue share model.")
    @Enumerated(EnumType.STRING)
    @Column(name = "revenue_share_model", nullable = false, length = 15)
    private RevenueShareModel revenueShareModel;

    @Doc(nullable = true, description = "Percentage, fixed rent or per-kWh amount according to the revenue share model.")
    @Column(name = "revenue_share_value", nullable = true, precision = 10, scale = 4)
    private BigDecimal revenueShareValue;

    @Doc(nullable = true, lengthMax = 64, description = "Payment-service payout beneficiary reference; no bank account data is stored here.")
    @Column(name = "payout_account_ref", nullable = true, length = 64)
    private String payoutAccountRef;

    @Doc(nullable = true, enumClass = KycStatus.class, description = "Kyc status.")
    @Enumerated(EnumType.STRING)
    @Column(name = "kyc_status", nullable = true, length = 11)
    private KycStatus kycStatus;

    @Doc(nullable = true, description = "Logical reference to auth_core.user_account; no database foreign key.")
    @Column(name = "auth_user_id", nullable = true)
    private UUID authUserId;

    @Doc(nullable = false, enumClass = RecordStatus.class, description = "Status.")
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 8)
    private RecordStatus status;
}
