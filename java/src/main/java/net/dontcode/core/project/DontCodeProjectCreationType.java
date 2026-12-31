package net.dontcode.core.project;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum DontCodeProjectCreationType {
    application("application");

    private final String value;

    DontCodeProjectCreationType(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static DontCodeProjectCreationType fromValue(String value) {
        if (value == null) return null;
        for (DontCodeProjectCreationType type : values()) {
            if (type.value.equalsIgnoreCase(value)) return type;
        }
        throw new IllegalArgumentException("Unknown creation type: " + value);
    }
}
