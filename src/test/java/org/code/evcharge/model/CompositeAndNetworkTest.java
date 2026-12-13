package org.code.evcharge.model;

import org.code.evcharge.entites.hub.HubFacilityId;
import org.code.evcharge.entites.hub.SessionMeterValueId;
import org.code.evcharge.enums.Measurand;
import org.code.evcharge.enums.NetworkType;
import org.code.evcharge.enums.NetworkTypeConverter;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class CompositeAndNetworkTest {
    @Test
    void compositeIdsCompareEveryKeyComponent() {
        HubFacilityId first = new HubFacilityId();
        first.setHubId(UUID.randomUUID());
        first.setFacilityId(UUID.randomUUID());
        HubFacilityId same = new HubFacilityId();
        same.setHubId(first.getHubId());
        same.setFacilityId(first.getFacilityId());
        assertEquals(first, same);
        assertEquals(first.hashCode(), same.hashCode());
        same.setFacilityId(UUID.randomUUID());
        assertNotEquals(first, same);

        SessionMeterValueId sample = meterId();
        SessionMeterValueId copy = meterId();
        copy.setSessionId(sample.getSessionId());
        assertEquals(sample, copy);
        assertEquals(sample.hashCode(), copy.hashCode());
        copy.setPhase("L1");
        assertNotEquals(sample, copy);
        copy.setPhase("");
        copy.setMeasurand(Measurand.SOC);
        assertNotEquals(sample, copy);
        copy.setMeasurand(sample.getMeasurand());
        copy.setSampledAt(sample.getSampledAt().plusSeconds(1));
        assertNotEquals(sample, copy);
    }

    @Test
    void networkConverterRoundTripsDictionaryValuesAndRejectsUnknownValues() {
        NetworkTypeConverter converter = new NetworkTypeConverter();
        String[] values = {"2G", "4G", "5G", "NB_IOT", "LTE_M"};
        for (String value : values) {
            NetworkType type = converter.convertToEntityAttribute(value);
            assertEquals(value, converter.convertToDatabaseColumn(type));
            assertEquals(value, type.toString());
        }
        assertNull(converter.convertToEntityAttribute(null));
        assertNull(converter.convertToDatabaseColumn(null));
        assertThrows(IllegalArgumentException.class,
                () -> converter.convertToEntityAttribute("6G"));
        assertThrows(IllegalArgumentException.class,
                () -> converter.convertToEntityAttribute(""));
    }

    private static SessionMeterValueId meterId() {
        SessionMeterValueId id = new SessionMeterValueId();
        id.setSessionId(UUID.randomUUID());
        id.setSampledAt(Instant.parse("2026-11-25T12:00:00Z"));
        id.setMeasurand(Measurand.ENERGY_ACTIVE_IMPORT_REGISTER);
        id.setPhase("");
        return id;
    }
}
