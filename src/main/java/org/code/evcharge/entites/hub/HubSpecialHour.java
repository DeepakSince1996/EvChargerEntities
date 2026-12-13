package org.code.evcharge.entites.hub;

import code.document.annotation.Doc;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;

import org.code.evcharge.entites.AuditedEntity;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "hub_special_hour",
        uniqueConstraints = @UniqueConstraint(name = "uk_hub_special_hour_scope", columnNames = {"hub_id", "special_date"}),
        check = @CheckConstraint(name = "ck_hub_special_hour",
                constraint = "is_closed or (open_time is not null and close_time is not null)"))
@Doc(name = "hub_special_hour", description = "Date-specific exceptions to a hub weekly operating schedule.")
@Getter
@Setter
public class HubSpecialHour extends AuditedEntity {
    @Doc(nullable = false, description = "Same-schema reference to Hub for hub.")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "hub_id", nullable = false)
    private Hub hub;

    @Doc(nullable = false, description = "Special date date.")
    @Column(name = "special_date", nullable = false)
    private LocalDate specialDate;

    @Doc(nullable = true, description = "Opening time in the hub local timezone.")
    @Column(name = "open_time", nullable = true)
    private LocalTime openTime;

    @Doc(nullable = true, description = "Closing time in the hub local timezone; earlier than opening means overnight.")
    @Column(name = "close_time", nullable = true)
    private LocalTime closeTime;

    @Doc(nullable = false, description = "Whether the hub is closed for the entire scheduled day.")
    @Column(name = "is_closed", nullable = false)
    private Boolean isClosed;

    @Doc(nullable = true, lengthMax = 150, description = "Reason.")
    @Column(name = "reason", nullable = true, length = 150)
    private String reason;
}
