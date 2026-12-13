package org.code.evcharge.model;

import code.document.annotation.Doc;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import jakarta.persistence.Version;

import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;

public final class ModelDictionary {
    private ModelDictionary() {
    }

    public static ObjectNode create() {
        ObjectMapper mapper = new ObjectMapper();
        ObjectNode root = mapper.createObjectNode();
        root.put("project", "EVChargeEnties");
        root.put("schema", "t_<org>_charger");
        ArrayNode entities = root.putArray("entities");
        for (Class<?> type : EvChargeModel.entities()) {
            Doc doc = Objects.requireNonNull(type.getAnnotation(Doc.class),
                    "Missing entity @Doc: " + type.getName());
            ObjectNode entity = entities.addObject();
            Table table = type.getAnnotation(Table.class);
            entity.put("name", table.name());
            entity.put("javaType", type.getName());
            entity.put("description", doc.description());
            ArrayNode uniqueConstraints = entity.putArray("uniqueConstraints");
            for (var constraint : table.uniqueConstraints()) {
                ObjectNode unique = uniqueConstraints.addObject();
                unique.put("name", constraint.name());
                ArrayNode columns = unique.putArray("columns");
                for (String column : constraint.columnNames()) {
                    columns.add(column);
                }
            }
            ArrayNode checks = entity.putArray("checkConstraints");
            for (var constraint : table.check()) {
                checks.addObject().put("name", constraint.name())
                        .put("constraint", constraint.constraint());
            }
            addFields(entity.putArray("fields"), type, false);
        }
        ArrayNode enums = root.putArray("enums");
        for (Class<? extends Enum<?>> type : EvChargeModel.enums()) {
            ObjectNode item = enums.addObject();
            item.put("name", type.getSimpleName());
            ArrayNode values = item.putArray("values");
            for (Enum<?> value : type.getEnumConstants()) {
                values.add(value.toString());
            }
        }
        return root;
    }

    private static void addFields(ArrayNode fields, Class<?> type, boolean compositeKey) {
        if (type.getSuperclass() != null && type.getSuperclass() != Object.class) {
            addFields(fields, type.getSuperclass(), compositeKey);
        }
        for (Field field : type.getDeclaredFields()) {
            if (Modifier.isStatic(field.getModifiers()) || field.isSynthetic()
                    || field.isAnnotationPresent(Transient.class)) {
                continue;
            }
            if (field.isAnnotationPresent(EmbeddedId.class)) {
                addFields(fields, field.getType(), true);
                continue;
            }
            Column column = field.getAnnotation(Column.class);
            JoinColumn join = field.getAnnotation(JoinColumn.class);
            // @MapsId associations repeat columns already documented by the embedded key.
            if (column == null && (join == null
                    || field.isAnnotationPresent(jakarta.persistence.MapsId.class))) {
                continue;
            }
            Doc doc = Objects.requireNonNull(field.getAnnotation(Doc.class),
                    "Missing field @Doc: " + type.getName() + "." + field.getName());
            ObjectNode item = fields.addObject();
            item.put("name", column != null ? column.name() : join.name());
            item.put("javaType", field.getType().getTypeName());
            item.put("required", column != null ? !column.nullable() : !join.nullable());
            item.put("primaryKey", compositeKey || field.isAnnotationPresent(Id.class));
            item.put("foreignKey", join != null || compositeKey
                    && (field.getName().equals("hubId") || field.getName().equals("sessionId")));
            item.put("description", doc.description());
            item.put("hidden", doc.hidden());
            item.put("optimisticLock", field.isAnnotationPresent(Version.class));
            if (column != null) {
                item.put("unique", column.unique());
                item.put("length", column.length());
                item.put("precision", column.precision());
                item.put("scale", column.scale());
                item.put("columnDefinition", column.columnDefinition());
            }
            if (field.getType().isEnum()) {
                ArrayNode values = item.putArray("allowedValues");
                for (Object value : field.getType().getEnumConstants()) {
                    values.add(value.toString());
                }
            }
        }
    }

    public static void main(String[] args) throws IOException {
        if (args.length != 1) {
            throw new IllegalArgumentException("Usage: ModelDictionary <output-json-path>");
        }
        Path output = Path.of(args[0]).toAbsolutePath();
        Files.createDirectories(output.getParent());
        new ObjectMapper().writerWithDefaultPrettyPrinter().writeValue(output.toFile(), create());
        System.out.println("Model dictionary written to " + output);
    }
}
