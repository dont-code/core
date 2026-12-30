package net.dontcode.core.project;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

/** Presentation of a report section as a list, table or graph. */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record DontCodeReportDisplay(
        @JsonProperty("kind") DontCodeReportDisplayKind kind,
        @JsonProperty("fields") List<DontCodeReportField> fields,
        @JsonProperty("titleField") String titleField,
        @JsonProperty("columns") List<DontCodeReportField> columns,
        @JsonProperty("type") DontCodeReportGraphType type,
        @JsonProperty("xField") String xField,
        @JsonProperty("xFieldType") String xFieldType,
        @JsonProperty("yFields") List<DontCodeReportGraphValue> yFields,
        @JsonProperty("seriesField") String seriesField,
        @JsonProperty("xLabel") String xLabel,
        @JsonProperty("yLabel") String yLabel,
        @JsonProperty("colors") List<String> colors) {

    @JsonCreator
    public DontCodeReportDisplay {
    }
}
