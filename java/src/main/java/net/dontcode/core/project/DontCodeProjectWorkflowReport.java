package net.dontcode.core.project;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonValue;
import com.fasterxml.jackson.databind.JsonNode;

import java.io.IOException;

/**
 * Reference to a report from a 'report' workflow: either the name of a report
 * defined in {@code content.creation.reports} or an inline {@link DontCodeProjectReport}.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record DontCodeProjectWorkflowReport(String name, DontCodeProjectReport inline) {

    public static DontCodeProjectWorkflowReport ofName(String name) {
        return new DontCodeProjectWorkflowReport(name, null);
    }

    public static DontCodeProjectWorkflowReport ofInline(DontCodeProjectReport report) {
        return new DontCodeProjectWorkflowReport(null, report);
    }

    @JsonCreator
    public static DontCodeProjectWorkflowReport fromJson(JsonNode node) throws IOException {
        if (node == null || node.isNull()) return null;
        if (node.isTextual()) return ofName(node.asText());
        return ofInline(DontCodeReportJson.treeToValue(node, DontCodeProjectReport.class));
    }

    @JsonValue
    public Object jsonValue() {
        return name != null ? name : inline;
    }
}
