package org.code.evcharge.model;

import code.document.impl.DocumentResource;
import org.code.evcharge.enums.ChargerStatus;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CodeModelDocumentationTest {
    @Test
    void registersSharedModelWithoutLosingServicePackagesOrDuplicatingEntries() {
        DocumentResource resource = DocumentResource.getInstance()
                .entityPackages(List.of("example.service.entity"))
                .enumClasses(List.of(ChargerStatus.class));
        CodeModelDocumentation.configure(resource);
        CodeModelDocumentation.configure(resource);
        assertEquals(List.of("example.service.entity", EvChargeModel.ENTITY_PACKAGE),
                resource.getEntityPkgs());
        assertTrue(EvChargeModel.entities().stream()
                .allMatch(type -> type.getPackageName().equals(EvChargeModel.ENTITY_PACKAGE)));
        assertEquals(EvChargeModel.enums().size(), resource.getEnumClasses().size());
        assertTrue(resource.getEnumClasses().containsAll(EvChargeModel.enums()));
        assertThrows(NullPointerException.class, () -> CodeModelDocumentation.configure(null));
    }
}
