package net.dontcode.core.repository;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.json.bind.annotation.JsonbCreator;
import jakarta.json.bind.annotation.JsonbProperty;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * The configuration of a repository, equivalent to the host application's
 * assets/config/*.json documents.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public record DontCodeRepositoryModel(
        @JsonProperty("$schema") @JsonbProperty("$schema") String schema,
        @JsonProperty("_id") @JsonbProperty("_id") String id,
        @JsonbProperty("repositoryName") String repositoryName,
        @JsonbProperty("name") String name,
        @JsonbProperty("description") String description,
        @JsonbProperty("storeApiUrl") String storeApiUrl,
        @JsonbProperty("projectApiUrl") String projectApiUrl,
        @JsonbProperty("documentApiUrl") String documentApiUrl,
        @JsonbProperty("generateApiUrl") String generateApiUrl,
        @JsonbProperty("applicationHostUrl") String applicationHostUrl,
        @JsonbProperty("webSocketUrl") String webSocketUrl,
        @JsonbProperty("plugins") List<DontCodePluginModel> plugins
) {
    public static final String COLLECTION_NAME = "repositories";
    public static final String FIELD_ID = "_id";
    public static final String FIELD_REPOSITORY_NAME = "repositoryName";
    public static final String FIELD_SCHEMA = "$schema";

    @JsonbCreator
    public DontCodeRepositoryModel(
            @JsonbProperty("$schema") String schema,
            @JsonbProperty("_id") String id,
            @JsonbProperty("repositoryName") String repositoryName,
            @JsonbProperty("name") String name,
            @JsonbProperty("description") String description,
            @JsonbProperty("storeApiUrl") String storeApiUrl,
            @JsonbProperty("projectApiUrl") String projectApiUrl,
            @JsonbProperty("documentApiUrl") String documentApiUrl,
            @JsonbProperty("generateApiUrl") String generateApiUrl,
            @JsonbProperty("applicationHostUrl") String applicationHostUrl,
            @JsonbProperty("webSocketUrl") String webSocketUrl,
            @JsonbProperty("plugins") List<DontCodePluginModel> plugins
    ) {
        this.schema = schema;
        this.id = id;
        this.repositoryName = repositoryName;
        this.name = name;
        this.description = description;
        this.storeApiUrl = storeApiUrl;
        this.projectApiUrl = projectApiUrl;
        this.documentApiUrl = documentApiUrl;
        this.generateApiUrl = generateApiUrl;
        this.applicationHostUrl = applicationHostUrl;
        this.webSocketUrl = webSocketUrl;
        this.plugins = plugins == null ? List.of() : List.copyOf(plugins);
    }

    public DontCodeRepositoryModel forRepository(String repositoryName) {
        return new DontCodeRepositoryModel(schema, id, repositoryName, name, description,
                storeApiUrl, projectApiUrl, documentApiUrl, generateApiUrl, applicationHostUrl,
                webSocketUrl, plugins);
    }

    public DontCodeRepositoryModel withPlugins(List<DontCodePluginModel> newPlugins) {
        return new DontCodeRepositoryModel(schema, id, repositoryName, name, description,
                storeApiUrl, projectApiUrl, documentApiUrl, generateApiUrl, applicationHostUrl,
                webSocketUrl, newPlugins);
    }

    public DontCodeRepositoryModel addPlugin(DontCodePluginModel plugin) {
        Objects.requireNonNull(plugin, "plugin");
        String pluginId = plugin.id();
        if (pluginId == null || pluginId.isBlank()) {
            throw new IllegalArgumentException("Plugin id is required");
        }
        if (findPlugin(pluginId).isPresent()) {
            throw new IllegalStateException("Plugin already exists: " + pluginId);
        }
        List<DontCodePluginModel> newPlugins = new ArrayList<>(plugins);
        newPlugins.add(plugin);
        return withPlugins(newPlugins);
    }

    public DontCodeRepositoryModel updatePlugin(String pluginId, DontCodePluginModel plugin) {
        Objects.requireNonNull(plugin, "plugin");
        int index = indexOfPlugin(pluginId);
        if (index < 0) {
            throw new IllegalArgumentException("Plugin not found: " + pluginId);
        }
        List<DontCodePluginModel> newPlugins = new ArrayList<>(plugins);
        newPlugins.set(index, plugin.withId(pluginId));
        return withPlugins(newPlugins);
    }

    public DontCodeRepositoryModel removePlugin(String pluginId) {
        int index = indexOfPlugin(pluginId);
        if (index < 0) {
            throw new IllegalArgumentException("Plugin not found: " + pluginId);
        }
        List<DontCodePluginModel> newPlugins = new ArrayList<>(plugins);
        newPlugins.remove(index);
        return withPlugins(newPlugins);
    }

    public Optional<DontCodePluginModel> findPlugin(String pluginId) {
        int index = indexOfPlugin(pluginId);
        return index < 0 ? Optional.empty() : Optional.of(plugins.get(index));
    }

    protected int indexOfPlugin(String pluginId) {
        if (pluginId == null) return -1;
        for (int i = 0; i < plugins.size(); i++) {
            if (pluginId.equals(plugins.get(i).id())) return i;
        }
        return -1;
    }
}
