package com.sample.config;

import java.util.List;
import java.util.Map;

public class AppConfig {
    private final String name;
    private final String version;
    private final boolean debug;
    private final Map<String, Boolean> featureFlags;
    private final List<String> pipelines;

    public AppConfig(
            String name,
            String version,
            boolean debug,
            Map<String, Boolean> featureFlags,
            List<String> pipelines) {
        this.name = name;
        this.version = version;
        this.debug = debug;
        this.featureFlags = featureFlags;
        this.pipelines = pipelines;
    }

    public static AppConfig defaultConfig() {
        return new AppConfig(
            "mini-social-platform",
                "1.0.0",
                true,
                Map.of(
                        "metrics", true,
                        "scheduling", true,
                        "validation", true,
                "serialization", true,
                "recommendations", true),
            List.of("profile-normalization", "social-graph", "community-discovery"));
    }

    public String getName() {
        return name;
    }

    public String getVersion() {
        return version;
    }

    public boolean isDebug() {
        return debug;
    }

    public Map<String, Boolean> getFeatureFlags() {
        return featureFlags;
    }

    public List<String> getPipelines() {
        return pipelines;
    }
}
