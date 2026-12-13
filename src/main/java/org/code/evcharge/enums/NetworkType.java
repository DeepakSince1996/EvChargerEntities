package org.code.evcharge.enums;
public enum NetworkType {
    TWO_G("2G"), FOUR_G("4G"), FIVE_G("5G"), NB_IOT("NB_IOT"), LTE_M("LTE_M");

    private final String databaseValue;

    NetworkType(String databaseValue) {
        this.databaseValue = databaseValue;
    }

    @Override
    public String toString() {
        return databaseValue;
    }
}
