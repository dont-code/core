package net.dontcode.core.project;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

/** A field/column displayed by a report. Accepts either a plain field name or a field object. */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record DontCodeReportField(
        @JsonProperty("field") String field,
        @JsonProperty("label") String label,
        @JsonProperty("format") String format,
        @JsonProperty("fieldPart") DontCodeReportFieldPart fieldPart,
        @JsonProperty("type") String type) {

    @JsonCreator
    public static DontCodeReportField fromJson(JsonNode node) {
        if (node == null || node.isNull()) return null;
        if (node.isTextual()) return new DontCodeReportField(node.asText(), null, null, null, null);
        return new DontCodeReportField(
                DontCodeReportJson.text(node.get("field")),
                DontCodeReportJson.text(node.get("label")),
                DontCodeReportJson.text(node.get("format")),
                DontCodeReportJson.fieldPart(node),
                DontCodeReportJson.text(node.get("type")));
    }
}
