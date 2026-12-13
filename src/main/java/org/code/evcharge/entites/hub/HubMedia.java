package org.code.evcharge.entites.hub;

import code.document.annotation.Doc;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import org.code.evcharge.entites.CreatedEntity;
import org.code.evcharge.enums.MediaType;

@Entity
@Table(name = "hub_media")
@Doc(name = "hub_media", description = "Photos, videos and documents associated with a hub.")
@Getter
@Setter
public class HubMedia extends CreatedEntity {
    @Doc(nullable = false, description = "Same-schema reference to Hub for hub.")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "hub_id", nullable = false)
    private Hub hub;

    @Doc(nullable = false, enumClass = MediaType.class, description = "Media type.")
    @Enumerated(EnumType.STRING)
    @Column(name = "media_type", nullable = false, length = 8)
    private MediaType mediaType;

    @Doc(nullable = false, lengthMax = 500, description = "Url.")
    @Column(name = "url", nullable = false, length = 500)
    private String url;

    @Doc(nullable = true, lengthMax = 150, description = "Caption.")
    @Column(name = "caption", nullable = true, length = 150)
    private String caption;

    @Doc(nullable = true, description = "Sort order.")
    @Column(name = "sort_order", nullable = true)
    private Short sortOrder;

    @Doc(nullable = false, description = "Is primary.")
    @Column(name = "is_primary", nullable = false)
    private Boolean isPrimary;
}
