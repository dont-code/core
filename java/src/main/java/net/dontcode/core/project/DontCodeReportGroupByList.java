package net.dontcode.core.project;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonValue;
import com.fasterxml.jackson.databind.JsonNode;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/**
 * Grouping configuration, which may be a single {@link DontCodeReportGroupBy}
 * object or an array of grouping specifications. The original shape is preserved
 * on serialization.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record DontCodeReportGroupByList(List<DontCodeReportGroupBy> groups, boolean singleObject) {

    public DontCodeReportGroupByList {
        groups = groups == null ? List.of() : List.copyOf(groups);
    }

    public static DontCodeReportGroupByList single(DontCodeReportGroupBy group) {
        return new DontCodeReportGroupByList(List.of(group), true);
    }

    public static DontCodeReportGroupByList of(DontCodeReportGroupBy... groups) {
        return new DontCodeReportGroupByList(Arrays.asList(groups), groups.length == 1);
    }

    @JsonCreator
    public static DontCodeReportGroupByList fromJson(JsonNode node) throws IOException {
        if (node == null || node.isNull()) return null;
        if (node.isArray()) {
            DontCodeReportGroupBy[] groups = DontCodeReportJson.treeToValue(node, DontCodeReportGroupBy[].class);
            return new DontCodeReportGroupByList(Arrays.asList(groups), false);
        }
        return single(DontCodeReportJson.treeToValue(node, DontCodeReportGroupBy.class));
    }

    @JsonValue
    public Object jsonValue() {
        if (singleObject && groups.size() == 1) return groups.get(0);
        return groups;
    }
}
