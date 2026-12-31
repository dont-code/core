package net.dontcode.core.project;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum DontCodeReportGraphType {
    bar("bar"),
    line("line"),
    pie("pie"),
    donut("donut"),
    area("area"),
    scatter("scatter");

    private final String value;

    DontCodeReportGraphType(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static DontCodeReportGraphType fromValue(String value) {
        if (value == null) return null;
        for (DontCodeReportGraphType type : values()) {
            if (type.value.equalsIgnoreCase(value) ||
                    ("doughnut".equalsIgnoreCase(value) && type == donut)) {
                return type;
            }
        }
        throw new IllegalArgumentException("Unknown report graph type: " + value);
    }
}
