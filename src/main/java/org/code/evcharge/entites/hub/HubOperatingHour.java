package org.code.evcharge.entites.hub;

import code.document.annotation.Doc;
import jakarta.persistence.*;
import java.time.LocalTime;

import org.code.evcharge.entites.AuditedEntity;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "hub_operating_hour",
        uniqueConstraints = @UniqueConstraint(name = "uk_hub_operating_hour_scope", columnNames = {"hub_id", "day_of_week", "slot_seq"}),
        check = @CheckConstraint(name = "ck_hub_operating_hour",
                constraint = "day_of_week between 1 and 7 and slot_seq > 0 and (is_closed or (open_time is not null and close_time is not null))"))
@Doc(name = "hub_operating_hour", description = "Weekly opening hours in the hub local timezone, including split shifts.")
@Getter
@Setter
public class HubOperatingHour extends AuditedEntity {
    @Doc(nullable = false, description = "Same-schema reference to Hub for hub.")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "hub_id", nullable = false)
    private Hub hub;

    @Doc(nullable = false, description = "ISO weekday: 1 is Monday and 7 is Sunday.")
    @Column(name = "day_of_week", nullable = false)
    private Short dayOfWeek;

    @Doc(nullable = false, description = "Slot sequence within a day for split shifts.")
    @Column(name = "slot_seq", nullable = false)
    private Short slotSeq;

    @Doc(nullable = true, description = "Opening time in the hub local timezone.")
    @Column(name = "open_time", nullable = true)
    private LocalTime openTime;

    @Doc(nullable = true, description = "Closing time in the hub local timezone; earlier than opening means overnight.")
    @Column(name = "close_time", nullable = true)
    private LocalTime closeTime;

    @Doc(nullable = false, description = "Whether the hub is closed for the entire scheduled day.")
    @Column(name = "is_closed", nullable = false)
    private Boolean isClosed;
}
