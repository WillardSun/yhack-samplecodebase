package com.sample.data;

import java.util.ArrayList;
import java.util.List;

public class EntityBatch {
    private final String batchId;
    private final List<Entity> entities;

    public EntityBatch(String batchId) {
        this.batchId = batchId;
        this.entities = new ArrayList<>();
    }

    public String getBatchId() {
        return batchId;
    }

    public void add(Entity entity) {
        entities.add(entity);
    }

    public int size() {
        return entities.size();
    }

    public List<Entity> getEntities() {
        return entities;
    }
}
