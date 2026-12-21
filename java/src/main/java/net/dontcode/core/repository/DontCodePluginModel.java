package net.dontcode.core.repository;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.json.bind.annotation.JsonbCreator;
import jakarta.json.bind.annotation.JsonbProperty;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * A plugin declared in a {@link DontCodeRepositoryModel}.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record DontCodePluginModel(
        @JsonbProperty("id") String id,
        @JsonProperty("display-name") @JsonAlias("displayName") @JsonbProperty("display-name") String displayName,
        @JsonbProperty("version") String version,
        @JsonbProperty("info") DontCodePluginInfoModel info,
        @JsonbProperty("config") Map<String, Object> config
) {
    @JsonbCreator
    public DontCodePluginModel(
            @JsonbProperty("id") String id,
            @JsonbProperty("display-name") String displayName,
            @JsonbProperty("version") String version,
            @JsonbProperty("info") DontCodePluginInfoModel info,
            @JsonbProperty("config") Map<String, Object> config
    ) {
        this.id = id;
        this.displayName = displayName;
        this.version = version;
        this.info = info;
        this.config = config == null
                ? Map.of()
                : Collections.unmodifiableMap(new LinkedHashMap<>(config));
    }

    public DontCodePluginModel withId(String pluginId) {
        return new DontCodePluginModel(pluginId, displayName, version, info, config);
    }
}
