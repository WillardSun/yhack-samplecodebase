package com.sample.core;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

public class BaseComponent {
    private final String componentName;
    private final Map<String, Object> metadata;

    public BaseComponent(String componentName) {
        this.componentName = componentName;
        this.metadata = new HashMap<>();
    }

    public String stamp() {
        return componentName + "@" + Instant.now();
    }

    public void setMeta(String key, Object value) {
        metadata.put(key, value);
    }

    public Object getMeta(String key) {
        return metadata.get(key);
    }

    public Object getMeta(String key, Object defaultValue) {
        return metadata.getOrDefault(key, defaultValue);
    }

    public void clearMeta() {
        metadata.clear();
    }
}
