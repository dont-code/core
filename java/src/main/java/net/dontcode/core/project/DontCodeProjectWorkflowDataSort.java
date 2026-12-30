package net.dontcode.core.project;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record DontCodeProjectWorkflowDataSort(
        @JsonProperty("field") String field,
        @JsonProperty("direction") DontCodeProjectWorkflowDataSortDirection direction,
        @JsonProperty("type") DontCodeProjectWorkflowDataSortType type) {

    /**
     * Workflow sort entries can be either a plain direction string
     * (e.g. {@code "Created": "ascending"}) or an object describing
     * {@code direction}, {@code type} and optionally {@code field}.
     */
    @JsonCreator
    public static DontCodeProjectWorkflowDataSort fromJson(JsonNode node) {
        if (node == null || node.isNull()) return null;
        if (node.isTextual()) {
            return new DontCodeProjectWorkflowDataSort(null,
                    DontCodeProjectWorkflowDataSortDirection.fromValue(node.asText()), null);
        }
        return new DontCodeProjectWorkflowDataSort(
                DontCodeReportJson.text(node.get("field")),
                DontCodeProjectWorkflowDataSortDirection.fromValue(DontCodeReportJson.text(node.get("direction"))),
                DontCodeProjectWorkflowDataSortType.fromValue(DontCodeReportJson.text(node.get("type"))));
    }
}
