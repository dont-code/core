package net.dontcode.core.project;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/** A value/series definition for a graph display. */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record DontCodeReportGraphValue(
        @JsonProperty("field") String field,
        @JsonProperty("aggregate") DontCodeReportAggregateOperation aggregate,
        @JsonProperty("type") String type,
        @JsonProperty("label") String label,
        @JsonProperty("color") String color,
        @JsonProperty("colors") List<String> colors) {

    @JsonCreator
    public DontCodeReportGraphValue {
    }
}
