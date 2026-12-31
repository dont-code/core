package net.dontcode.core.project;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum DontCodeReportGroupShow {
    All("All"),
    OnlyLowest("OnlyLowest"),
    OnlyHighest("OnlyHighest");

    private final String value;

    DontCodeReportGroupShow(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static DontCodeReportGroupShow fromValue(String value) {
        if (value == null) return null;
        for (DontCodeReportGroupShow show : values()) {
            if (show.value.equalsIgnoreCase(value)) return show;
        }
        throw new IllegalArgumentException("Unknown report group show: " + value);
    }
}
