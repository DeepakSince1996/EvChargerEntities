package org.code.evcharge.entites.hub;

import code.document.annotation.Doc;
import jakarta.persistence.*;
import java.time.Instant;
import lombok.Getter;
import lombok.Setter;

import org.code.evcharge.entites.AuditedEntity;
import org.code.evcharge.enums.QrStatus;
import org.code.evcharge.enums.QrTargetType;

@Entity
@Table(name = "qr_code")
@Doc(name = "qr_code", description = "A versioned QR token and downloadable sticker files for a charger or connector.")
@Getter
@Setter
public class QrCode extends AuditedEntity {
    @Doc(nullable = false, unique = true, lengthMax = 40, description = "Random unique QR token mirrored in the system QR directory.")
    @Column(name = "qr_token", nullable = false, unique = true, length = 40)
    private String qrToken;

    @Doc(nullable = false, enumClass = QrTargetType.class, description = "Target type.")
    @Enumerated(EnumType.STRING)
    @Column(name = "target_type", nullable = false, length = 9)
    private QrTargetType targetType;

    @Doc(nullable = false, description = "Same-schema reference to Charger for charger.")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "charger_id", nullable = false)
    private Charger charger;

    @Doc(nullable = true, description = "Same-schema reference to Connector for connector.")
    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "connector_id", nullable = true)
    private Connector connector;

    @Doc(nullable = false, lengthMax = 500, description = "Deep link url.")
    @Column(name = "deep_link_url", nullable = false, length = 500)
    private String deepLinkUrl;

    @Doc(nullable = true, lengthMax = 200, description = "Short url.")
    @Column(name = "short_url", nullable = true, length = 200)
    private String shortUrl;

    @Doc(nullable = true, lengthMax = 500, description = "Png url.")
    @Column(name = "png_url", nullable = true, length = 500)
    private String pngUrl;

    @Doc(nullable = true, lengthMax = 500, description = "Pdf url.")
    @Column(name = "pdf_url", nullable = true, length = 500)
    private String pdfUrl;

    @Doc(nullable = false, description = "Version.")
    @Column(name = "version", nullable = false)
    private Short version;

    @Doc(nullable = false, enumClass = QrStatus.class, description = "Status.")
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 17)
    private QrStatus status;

    @Doc(nullable = false, description = "Generated at timestamp in UTC.")
    @Column(name = "generated_at", nullable = false, columnDefinition = "timestamptz")
    private Instant generatedAt;

    @Doc(nullable = true, description = "Printed at timestamp in UTC.")
    @Column(name = "printed_at", nullable = true, columnDefinition = "timestamptz")
    private Instant printedAt;

    @Doc(nullable = true, description = "Revoked at timestamp in UTC.")
    @Column(name = "revoked_at", nullable = true, columnDefinition = "timestamptz")
    private Instant revokedAt;
}
