package org.code.evcharge.entites.hub;

import code.document.annotation.Doc;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import org.code.evcharge.entites.CreatedEntity;
import org.code.evcharge.enums.MediaType;

@Entity
@Table(name = "charger_media")
@Doc(name = "charger_media", description = "Images, videos and documents identifying an installed charger.")
@Getter
@Setter
public class ChargerMedia extends CreatedEntity {
    @Doc(nullable = false, description = "Same-schema reference to Charger for charger.")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "charger_id", nullable = false)
    private Charger charger;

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
