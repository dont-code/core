package net.dontcode.core.project;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/** Grouping specification for a report or a report section. */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record DontCodeReportGroupBy(
        @JsonProperty("field") String field,
        @JsonProperty("fieldPart") @JsonAlias("datePart") DontCodeReportFieldPart fieldPart,
        @JsonProperty("type") String type,
        @JsonProperty("aggregates") List<DontCodeReportAggregate> aggregates,
        @JsonProperty("show") DontCodeReportGroupShow show,
        @JsonProperty("label") String label,
        @JsonProperty("headerRows") Boolean headerRows) {

    @JsonCreator
    public DontCodeReportGroupBy {
    }
}
