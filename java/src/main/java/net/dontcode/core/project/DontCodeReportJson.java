package net.dontcode.core.project;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;

/** Small helper shared by the polymorphic Jackson creators of the project model. */
final class DontCodeReportJson {
    private static final ObjectMapper MAPPER = new ObjectMapper();

    private DontCodeReportJson() {
    }

    static <T> T treeToValue(JsonNode node, Class<T> type) throws IOException {
        return MAPPER.treeToValue(node, type);
    }

    static String text(JsonNode node) {
        return node == null || node.isNull() ? null : node.asText();
    }

    static DontCodeReportFieldPart fieldPart(JsonNode node) {
        if (node == null || node.isNull()) return null;
        if (node.has("fieldPart")) return DontCodeReportFieldPart.fromValue(text(node.get("fieldPart")));
        return DontCodeReportFieldPart.fromValue(text(node.get("datePart")));
    }
}
