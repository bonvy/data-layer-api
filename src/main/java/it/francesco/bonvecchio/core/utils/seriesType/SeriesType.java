package it.francesco.bonvecchio.core.utils.seriesType;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Arrays;

public enum SeriesType {

    CLOSE("close"),
    OPEN("open"),
    HIGH("high"),
    LOW("low");

    private final String value;

    SeriesType(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static SeriesType fromString(String value) {
        return Arrays.stream(SeriesType.values())
                .filter(seriesType -> seriesType.value.equalsIgnoreCase(value))
                .findFirst().orElseThrow(() -> new IllegalArgumentException(
                        "Invalid SeriesType: " + value + ". Allowed: " +
                                Arrays.toString(SeriesType.values())
                ));
    }

    @Override
    public String toString() {
        return value;
    }
}
