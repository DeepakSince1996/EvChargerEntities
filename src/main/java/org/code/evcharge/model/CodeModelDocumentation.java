package org.code.evcharge.model;

import code.document.impl.DocumentResource;

import java.util.List;
import java.util.Objects;

public final class CodeModelDocumentation {
    private CodeModelDocumentation() {
    }

    public static DocumentResource configure(DocumentResource resource) {
        Objects.requireNonNull(resource, "DocumentResource is required");
        if (!resource.getEntityPkgs().contains(EvChargeModel.ENTITY_PACKAGE)) {
            resource.entityPackages(List.of(EvChargeModel.ENTITY_PACKAGE));
        }
        List<Class<? extends Enum<?>>> missing = EvChargeModel.enums().stream()
                .filter(type -> !resource.getEnumClasses().contains(type))
                .toList();
        return resource.enumClasses(missing);
    }
}
