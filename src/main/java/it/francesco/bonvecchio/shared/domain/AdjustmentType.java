package it.francesco.bonvecchio.shared.domain;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Arrays;

public enum AdjustmentType {

    FORWARD_SPLIT("forward_split"), REVERSE_SPLIT("reverse_split"), STOCK_DIVIDEND("stock_dividend");

    private final String value;

    AdjustmentType(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static AdjustmentType fromString(String value) {
        return Arrays.stream(AdjustmentType.values()).filter(adjustmentType -> adjustmentType.value.equalsIgnoreCase(value)).findFirst().orElseThrow(() -> new IllegalArgumentException("Invalid AdjustmentType: " + value + ". Allowed: " + Arrays.toString(AdjustmentType.values())));
    }

    @Override
    public String toString() {
        return value;
    }
}
