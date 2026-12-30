package net.dontcode.core.project;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record DontCodeFieldReference(
        @JsonProperty("toType") String toType,
        @JsonProperty("referenceType") DontCodeFieldReferenceType referenceType,
        @JsonProperty("field") String field,
        @JsonProperty("type") String type) {

    @JsonCreator
    public DontCodeFieldReference {
    }
}
