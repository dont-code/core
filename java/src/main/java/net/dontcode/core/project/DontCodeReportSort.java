package net.dontcode.core.project;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

/** Sort specification for a single report field. */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record DontCodeReportSort(
        @JsonProperty("field") String field,
        @JsonProperty("direction") DontCodeReportSortDirection direction,
        @JsonProperty("fieldPart") @JsonAlias("datePart") DontCodeReportFieldPart fieldPart,
        @JsonProperty("type") String type) {

    @JsonCreator
    public DontCodeReportSort {
    }
}
