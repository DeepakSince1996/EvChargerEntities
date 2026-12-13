package org.code.evcharge.enums;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class NetworkTypeConverter implements AttributeConverter<NetworkType, String> {
    @Override
    public String convertToDatabaseColumn(NetworkType value) {
        if (value == null) return null;
        return value.toString();
    }

    @Override
    public NetworkType convertToEntityAttribute(String value) {
        if (value == null) return null;
        return switch (value) {
            case "2G" -> NetworkType.TWO_G;
            case "4G" -> NetworkType.FOUR_G;
            case "5G" -> NetworkType.FIVE_G;
            case "NB_IOT" -> NetworkType.NB_IOT;
            case "LTE_M" -> NetworkType.LTE_M;
            default -> throw new IllegalArgumentException("Unknown network type: " + value);
        };
    }
}
