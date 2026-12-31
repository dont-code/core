package net.dontcode.core.project;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Granularity used when sorting, grouping or displaying a part of a field's value.
 * Date parts are formatted in UTC and are chronologically sortable as strings:
 * {@code 2026}, {@code 2026-03}, {@code 2026-W12}, {@code 2026-03-15}.
 */
public enum DontCodeReportFieldPart {
    Year("Year"),
    Month("Month"),
    Week("Week"),
    Day("Day");

    private final String value;

    DontCodeReportFieldPart(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static DontCodeReportFieldPart fromValue(String value) {
        if (value == null) return null;
        for (DontCodeReportFieldPart part : values()) {
            if (part.value.equalsIgnoreCase(value)) return part;
        }
        throw new IllegalArgumentException("Unknown report field part: " + value);
    }
}
