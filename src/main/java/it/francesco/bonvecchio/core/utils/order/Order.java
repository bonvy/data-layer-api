package it.francesco.bonvecchio.core.utils.order;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.util.Arrays;

public enum Order {

    ASC("asc"), DESC("desc");

    private final String value;

    Order(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static Order fromString(String value) {
        return Arrays.stream(Order.values()).filter(order -> order.value.equalsIgnoreCase(value)).findFirst().orElseThrow(() -> new IllegalArgumentException("Invalid Order: " + value + ". Allowed: " + Arrays.toString(Order.values())));
    }

    @Override
    public String toString() {
        return value;
    }
}