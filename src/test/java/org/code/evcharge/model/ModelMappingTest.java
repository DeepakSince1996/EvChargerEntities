package org.code.evcharge.model;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;

import org.code.evcharge.entites.hub.Hub;
import org.code.evcharge.entites.hub.HubFacility;
import org.code.evcharge.entites.hub.SessionMeterValue;
import org.code.evcharge.entites.AuditedEntity;
import org.code.evcharge.entites.AuditedRecord;
import org.code.evcharge.enums.ParkingType;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.junit.jupiter.api.Test;

import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.List;

import static java.util.Map.entry;
import static org.junit.jupiter.api.Assertions.*;

class ModelMappingTest {
    private static final Map<String, Integer> EXPECTED_FIELDS = Map.ofEntries(
            entry("address", 22), entry("hub_group", 12), entry("hub", 32),
            entry("hub_host", 24), entry("hub_operating_hour", 13), entry("hub_special_hour", 13),
            entry("hub_facility", 10), entry("hub_media", 9), entry("charger", 40),
            entry("charger_sim", 22), entry("charger_media", 9), entry("charger_configuration", 13),
            entry("charger_status_log", 7), entry("charger_lifecycle_event", 9),
            entry("utilization_daily", 13), entry("evse", 13), entry("connector", 19),
            entry("connector_status_log", 7), entry("qr_code", 20), entry("tariff", 21),
            entry("tariff_component", 16), entry("tariff_restriction", 22),
            entry("tariff_assignment", 18), entry("coupon", 23), entry("coupon_scope", 8),
            entry("coupon_redemption", 7), entry("reservation", 17),
            entry("charging_session", 52), entry("session_meter_value", 9),
            entry("session_status_event", 7), entry("session_cost_line", 13),
            entry("charger_fault", 21), entry("remote_command", 17),
            entry("firmware_update_job", 18), entry("diagnostics_request", 10),
            entry("bulk_job", 17), entry("bulk_job_item", 7),
            entry("charging_profile", 20), entry("outbox_event", 10));

    @Test
    void parkingTypeIsExposedAsAStringEnumInTheDictionary() throws Exception {
        var field = Hub.class.getDeclaredField("parkingTypeId");
        assertEquals(ParkingType.class, field.getType());
        assertEquals(EnumType.STRING, field.getAnnotation(Enumerated.class).value());
        assertTrue(EvChargeModel.enums().contains(ParkingType.class));

        JsonNode hub = findNamed(ModelDictionary.create().get("entities"), "hub");
        JsonNode parkingType = findNamed(hub.get("fields"), "parking_type_id");
        assertFalse(parkingType.get("required").asBoolean());
        assertEquals(new ObjectMapper().valueToTree(List.of(
                "OPEN_AIR", "COVERED", "UNDERGROUND", "MULTI_LEVEL", "ON_STREET",
                "HIGHWAY", "PRIVATE_DRIVEWAY", "FLEET_DEPOT")), parkingType.get("allowedValues"));
    }

    private static JsonNode findNamed(JsonNode nodes, String name) {
        for (JsonNode node : nodes) {
            if (name.equals(node.path("name").asText())) return node;
        }
        fail("Missing item: " + name);
        return null;
    }

    @Test
    void dictionaryMatchesEverySpecifiedTableAndFieldCountIncludingInheritedAndCompositeFields()
            throws Exception {
        JsonNode document = ModelDictionary.create();
        assertEquals(39, document.get("entities").size());
        Map<String, Integer> actual = new HashMap<>();
        for (JsonNode entity : document.get("entities")) {
            String name = entity.get("name").asText();
            assertNull(actual.put(name, entity.get("fields").size()), "Duplicate table " + name);
            for (JsonNode field : entity.get("fields")) {
                assertFalse(field.get("description").asText().isBlank(), name + ": missing description");
                assertNotEquals("tenant_id", field.get("name").asText());
            }
        }
        assertEquals(EXPECTED_FIELDS, actual);
        Path output = Path.of("target", "model-dictionary.json");
        ModelDictionary.main(new String[]{output.toString()});
        assertEquals(document, new ObjectMapper().readTree(output.toFile()));
    }

    @Test
    void allEntitiesBootstrapWithPostgresSpatialTypesWithoutDatabaseOrTenantSchema() {
        StandardServiceRegistry registry = new StandardServiceRegistryBuilder()
                .applySetting("hibernate.dialect", "org.hibernate.dialect.PostgreSQLDialect")
                .applySetting("hibernate.boot.allow_jdbc_metadata_access", false)
                .applySetting("hibernate.connection.provider_class",
                        "org.hibernate.engine.jdbc.connections.internal.UserSuppliedConnectionProviderImpl")
                .build();
        try {
            MetadataSources sources = new MetadataSources(registry);
            for (Class<?> entity : EvChargeModel.entities()) {
                assertNotNull(entity.getAnnotation(Entity.class));
                assertEquals("", entity.getAnnotation(Table.class).schema());
                sources.addAnnotatedClass(entity);
            }
            Metadata metadata = sources.buildMetadata();
            assertEquals(39, metadata.getEntityBindings().size());
            for (var binding : metadata.getEntityBindings()) {
                String name = binding.getTable().getName();
                assertEquals(EXPECTED_FIELDS.get(name), binding.getTable().getColumnSpan(), name);
                assertFalse(binding.getTable().getColumns().stream()
                        .anyMatch(column -> column.getName().equals("tenant_id")));
                Class<?> entity = EvChargeModel.entities().stream()
                        .filter(type -> type.getName().equals(binding.getClassName()))
                        .findFirst().orElseThrow();
                if (AuditedEntity.class.isAssignableFrom(entity)
                        || AuditedRecord.class.isAssignableFrom(entity)) {
                    assertEquals("deleted_at is null", binding.getWhere(), name);
                    assertNotNull(binding.getVersion(), name);
                }
            }
            assertEquals(2, metadata.getEntityBinding(HubFacility.class.getName())
                    .getIdentifier().getColumnSpan());
            assertEquals(4, metadata.getEntityBinding(SessionMeterValue.class.getName())
                    .getIdentifier().getColumnSpan());
            try (var sessionFactory = metadata.buildSessionFactory()) {
                assertTrue(sessionFactory.isOpen());
            }
        } finally {
            StandardServiceRegistryBuilder.destroy(registry);
        }
    }
}
