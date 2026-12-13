package org.code.evcharge.entites.hub;

import code.document.annotation.Doc;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import org.code.evcharge.entites.AuditedEntity;
import org.code.evcharge.enums.HubGroupType;

@Entity
@Table(name = "hub_group")
@Doc(name = "hub_group", description = "A hierarchy of groups used to organize charging hubs.")
@Getter
@Setter
public class HubGroup extends AuditedEntity {
    @Doc(nullable = false, lengthMax = 30, description = "Unique code identifying this hub group.")
    @Column(name = "code", nullable = false, length = 30, unique = true)
    private String code;

    @Doc(nullable = false, lengthMax = 100, description = "Display name of this hub group.")
    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Doc(nullable = false, enumClass = HubGroupType.class, description = "Classification of this hub group.")
    @Enumerated(EnumType.STRING)
    @Column(name = "group_type", nullable = false)
    private HubGroupType groupType;

    @Doc(nullable = true, description = "Parent group in the hub hierarchy.")
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_group_id", nullable = true)
    private HubGroup parentGroup;

    @Doc(nullable = true, lengthMax = 300, description = "Additional description of this hub group.")
    @Column(name = "description", nullable = true, length = 300)
    private String description;
}
