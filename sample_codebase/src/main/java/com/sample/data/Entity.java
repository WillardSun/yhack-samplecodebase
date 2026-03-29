package com.sample.data;

import java.util.HashMap;
import java.util.Map;

public class Entity {
    private final String entityId;
    private final Map<String, String> attributes;

    public Entity(String entityId) {
        this.entityId = entityId;
        this.attributes = new HashMap<>();
    }

    public Entity(String entityId, Map<String, String> attributes) {
        this.entityId = entityId;
        this.attributes = new HashMap<>(attributes);
    }

    public String getEntityId() {
        return entityId;
    }

    public void setAttribute(String key, String value) {
        attributes.put(key, value);
    }

    public String getAttribute(String key) {
        return attributes.get(key);
    }

    public String getAttributeOrDefault(String key, String defaultValue) {
        return attributes.getOrDefault(key, defaultValue);
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }
}
