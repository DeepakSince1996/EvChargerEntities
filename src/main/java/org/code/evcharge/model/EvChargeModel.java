package org.code.evcharge.model;

import org.code.evcharge.entites.hub.*;
import org.code.evcharge.enums.*;

import java.util.List;

public final class EvChargeModel {
    public static final String ENTITY_PACKAGE = "org.code.evcharge.entites.hub";

    private EvChargeModel() {
    }

    public static List<Class<?>> entities() {
        return List.of(
                Address.class, HubGroup.class, Hub.class, HubHost.class,
                HubOperatingHour.class, HubSpecialHour.class, HubFacility.class, HubMedia.class,
                Charger.class, ChargerSim.class, ChargerMedia.class, ChargerConfiguration.class,
                ChargerStatusLog.class, ChargerLifecycleEvent.class, UtilizationDaily.class,
                Evse.class, Connector.class, ConnectorStatusLog.class, QrCode.class,
                Tariff.class, TariffComponent.class, TariffRestriction.class, TariffAssignment.class,
                Coupon.class, CouponScope.class, CouponRedemption.class,
                Reservation.class, ChargingSession.class, SessionMeterValue.class,
                SessionStatusEvent.class, SessionCostLine.class, ChargerFault.class,
                RemoteCommand.class, FirmwareUpdateJob.class, DiagnosticsRequest.class,
                BulkJob.class, BulkJobItem.class, ChargingProfile.class, OutboxEvent.class);
    }

    public static List<Class<? extends Enum<?>>> enums() {
        return List.of(
                Availability.class, BulkItemStatus.class, BulkJobStatus.class, BulkJobType.class,
                ChargerLifecycle.class, ChargerStatus.class, CommandStatus.class, CommandType.class,
                ComponentType.class, ConfigSource.class, ConnectorFormat.class, ConnectorStatus.class,
                CouponScopeType.class, CustomerSegment.class, DiagStatus.class, DiscountType.class,
                FaultSeverity.class, FaultStatus.class, FirmwareJobStatus.class, HostType.class,
                HubAccessType.class, HubGroupType.class, HubOwnerType.class, HubStatus.class,
                KycStatus.class, LifecycleEvent.class, Measurand.class, MediaType.class,
                NetworkType.class, OcppVersion.class, OutboxStatus.class, ParkingType.class, PaymentStatus.class,
                PeriodLabel.class, ProfileKind.class, ProfilePurpose.class, QrStatus.class,
                QrTargetType.class, RateUnit.class, ReadingContext.class, RecordStatus.class,
                RedemptionStatus.class, RequestSource.class, ReservationStatus.class,
                RevenueShareModel.class, SessionAuthMethod.class, SessionStatus.class,
                SimStatus.class, SiteType.class, StatusSource.class, StopReason.class,
                SupplyType.class, TariffScope.class, TariffStatus.class, TariffType.class);
    }
}
