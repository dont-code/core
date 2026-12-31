package net.dontcode.core.project;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Optional;

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record DontCodeProjectEntity(
        @JsonProperty("name") String name,
        @JsonProperty("fields") DontCodeProjectField[] fields,
        @JsonProperty("compatibleWith") String[] compatibleWith,
        @JsonProperty("from") String from) {

    @JsonCreator
    public DontCodeProjectEntity {
    }

    public DontCodeProjectEntity(String name, DontCodeProjectField[] fields) {
        this(name, fields, null, null);
    }

    @JsonIgnore
    public Optional<String[]> getOptionalCompatibleWith() {
        return Optional.ofNullable(compatibleWith);
    }
}
