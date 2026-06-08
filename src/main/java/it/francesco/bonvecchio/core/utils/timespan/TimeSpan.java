package it.francesco.bonvecchio.core.utils.timespan;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Arrays;

public enum TimeSpan {

    MINUTE("minute"),
    HOUR("hour"),
    DAY("day"),
    WEEK("week"),
    MONTH("month"),
    QUARTER("quarter"),
    YEAR("year");

    private final String value;

    TimeSpan(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static TimeSpan fromString(String value) {

        return Arrays.stream(TimeSpan.values())
                .filter(m -> m.value.equalsIgnoreCase(value))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Invalid TimeSpan: " + value + ". Allowed: " +
                                Arrays.toString(TimeSpan.values())
                ));
    }

    @Override
    public String toString() {
        return value;
    }
}
